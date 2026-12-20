package com.example.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.data.local.SavedMixEntity
import com.example.data.model.BATCH_MAX_GRAMS
import com.example.data.model.BATCH_MIN_GRAMS
import com.example.data.model.ComputedBatchSummary
import com.example.data.model.CustomCategory
import com.example.data.model.CustomEffectRecipe
import com.example.data.model.FactoryPaintColor
import com.example.data.model.FinishType
import com.example.data.model.Manufacturer
import com.example.data.model.MixUnit
import com.example.data.model.MixingBank
import com.example.data.model.PaintEra
import com.example.data.model.SortOption
import com.example.data.model.WorkbenchMode
import com.example.data.repository.PaintCatalogRepository
import com.example.data.repository.SavedMixRepository
import com.example.domain.MixingCalculatorEngine
import com.example.domain.ProAccessPolicy
import com.example.domain.ProFeatureReason
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

enum class AppTab(val label: String) {
    WORKBENCH("Workbench"),
    CUSTOM_FX("Custom FX"),
    SAVED("Saved Mixes")
}

sealed interface ActiveFormula {
    data class Factory(val color: FactoryPaintColor, val manufacturer: Manufacturer) : ActiveFormula
    data class Custom(val recipe: CustomEffectRecipe) : ActiveFormula
}

data class CoatLabUiState(
    val activeTab: AppTab = AppTab.WORKBENCH,
    val workbenchMode: WorkbenchMode = WorkbenchMode.FACTORY,
    val selectedManufacturerId: String? = null, // null = All manufacturers
    val selectedEra: PaintEra = PaintEra.ALL,
    val selectedSortOption: SortOption = SortOption.DEFAULT,
    val selectedCustomCategory: CustomCategory = CustomCategory.ALL,
    val searchQuery: String = "",
    val savedSearchQuery: String = "",
    val showFavoritesOnly: Boolean = false,
    val activeFormula: ActiveFormula? = null,
    val selectedBank: MixingBank = MixingBank.PPG_DMD,
    val batchGrams: Double = 100.0, // Default 100g test batch (scales up to Gallon with Pro)
    val selectedUnit: MixUnit = MixUnit.GRAMS,
    val tweakMultipliers: Map<String, Double> = emptyMap(),
    val pouredComponentIds: Set<String> = emptySet(),
    val showSaveDialog: Boolean = false,
    val editingSavedMix: SavedMixEntity? = null,
    val lastDeletedMix: SavedMixEntity? = null,
    val proSheetReason: ProFeatureReason? = null
)

class CoatLabViewModel(
    val catalogRepo: PaintCatalogRepository,
    private val savedRepo: SavedMixRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(CoatLabUiState())
    val uiState: StateFlow<CoatLabUiState> = _uiState.asStateFlow()

    val savedMixes: StateFlow<List<SavedMixEntity>> = savedRepo.savedMixes
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val favoriteIds: StateFlow<Set<String>> = combine(savedRepo.favoriteIds) { array ->
        array.first().toSet()
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptySet())

    val colorCountsByManufacturer: Map<String, Int> = catalogRepo.factoryColors
        .groupingBy { it.manufacturerId }
        .eachCount()

    val filteredFactoryColors: StateFlow<List<FactoryPaintColor>> = combine(
        _uiState,
        favoriteIds
    ) { state, favs ->
        val query = state.searchQuery.trim().lowercase()
        val filtered = catalogRepo.factoryColors.filter { color ->
            val mfgMatch = state.selectedManufacturerId == null || color.manufacturerId == state.selectedManufacturerId
            val eraMatch = when (state.selectedEra) {
                PaintEra.ALL -> true
                PaintEra.CLASSIC -> color.isClassic
                PaintEra.MODERN -> !color.isClassic
                PaintEra.TRICOAT -> color.finishType == FinishType.TRI_COAT || color.finishType == FinishType.COLOR_SHIFT
                PaintEra.METALLIC -> color.finishType == FinishType.METALLIC || color.finishType == FinishType.PEARL
            }
            val favMatch = !state.showFavoritesOnly || favs.contains(color.id)
            val mfgName = catalogRepo.manufacturerById(color.manufacturerId)?.name?.lowercase().orEmpty()
            val textMatch = query.isEmpty() ||
                color.name.lowercase().contains(query) ||
                color.oemCode.lowercase().contains(query) ||
                color.notableModels.lowercase().contains(query) ||
                color.years.lowercase().contains(query) ||
                mfgName.contains(query)
            mfgMatch && eraMatch && favMatch && textMatch
        }
        when (state.selectedSortOption) {
            SortOption.DEFAULT -> filtered
            SortOption.CODE_ASC -> filtered.sortedBy { it.oemCode.lowercase() }
            SortOption.NAME_ASC -> filtered.sortedBy { it.name.lowercase() }
            SortOption.CLASSIC_FIRST -> filtered.sortedWith(compareByDescending<FactoryPaintColor> { it.isClassic }.thenBy { it.name.lowercase() })
            SortOption.MODERN_FIRST -> filtered.sortedWith(compareBy<FactoryPaintColor> { it.isClassic }.thenBy { it.name.lowercase() })
        }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), catalogRepo.factoryColors)

    val bookmarkedFactoryColors: StateFlow<List<FactoryPaintColor>> = combine(
        favoriteIds,
        _uiState
    ) { favs, state ->
        val q = state.savedSearchQuery.trim().lowercase()
        catalogRepo.factoryColors.filter { color ->
            favs.contains(color.id) && (q.isEmpty() ||
                color.name.lowercase().contains(q) ||
                color.oemCode.lowercase().contains(q) ||
                catalogRepo.manufacturerById(color.manufacturerId)?.name?.lowercase()?.contains(q) == true)
        }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val bookmarkedCustomRecipes: StateFlow<List<CustomEffectRecipe>> = combine(
        favoriteIds,
        _uiState
    ) { favs, state ->
        val q = state.savedSearchQuery.trim().lowercase()
        catalogRepo.customRecipes.filter { recipe ->
            favs.contains(recipe.id) && (q.isEmpty() ||
                recipe.name.lowercase().contains(q) ||
                recipe.productCode.lowercase().contains(q) ||
                recipe.brand.lowercase().contains(q))
        }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val filteredCustomRecipes: StateFlow<List<CustomEffectRecipe>> = combine(
        _uiState,
        favoriteIds
    ) { state, favs ->
        val query = state.searchQuery.trim().lowercase()
        catalogRepo.customRecipes.filter { recipe ->
            val catMatch = state.selectedCustomCategory == CustomCategory.ALL || recipe.category == state.selectedCustomCategory
            val favMatch = !state.showFavoritesOnly || favs.contains(recipe.id)
            val textMatch = query.isEmpty() ||
                recipe.name.lowercase().contains(query) ||
                recipe.brand.lowercase().contains(query) ||
                recipe.productCode.lowercase().contains(query) ||
                recipe.subtitle.lowercase().contains(query)
            catMatch && favMatch && textMatch
        }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), catalogRepo.customRecipes)

    val filteredSavedMixes: StateFlow<List<SavedMixEntity>> = combine(
        savedMixes,
        _uiState
    ) { mixes, state ->
        val q = state.savedSearchQuery.trim().lowercase()
        if (q.isEmpty()) mixes
        else mixes.filter {
            it.title.lowercase().contains(q) ||
                it.vehicleOrNote.lowercase().contains(q) ||
                it.sourceColorName.lowercase().contains(q) ||
                it.sourceCode.lowercase().contains(q)
        }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun selectTab(tab: AppTab) {
        _uiState.update {
            it.copy(
                activeTab = tab,
                workbenchMode = if (tab == AppTab.CUSTOM_FX) WorkbenchMode.CUSTOM else if (tab == AppTab.WORKBENCH) WorkbenchMode.FACTORY else it.workbenchMode,
                activeFormula = null
            )
        }
    }

    fun selectWorkbenchMode(mode: WorkbenchMode) {
        _uiState.update { it.copy(workbenchMode = mode, showFavoritesOnly = false) }
    }

    fun selectManufacturer(id: String?) {
        _uiState.update { it.copy(selectedManufacturerId = id) }
    }

    fun selectEra(era: PaintEra) {
        _uiState.update { it.copy(selectedEra = era) }
    }

    fun selectSortOption(option: SortOption) {
        _uiState.update { it.copy(selectedSortOption = option) }
    }

    fun selectCustomCategory(category: CustomCategory) {
        _uiState.update { it.copy(selectedCustomCategory = category) }
    }

    fun updateSearchQuery(query: String) {
        _uiState.update { it.copy(searchQuery = query) }
    }

    fun updateSavedSearchQuery(query: String) {
        _uiState.update { it.copy(savedSearchQuery = query) }
    }

    fun toggleFavoritesOnly() {
        _uiState.update { it.copy(showFavoritesOnly = !it.showFavoritesOnly) }
    }

    fun clearFilters() {
        _uiState.update {
            it.copy(
                selectedManufacturerId = null,
                selectedEra = PaintEra.ALL,
                selectedSortOption = SortOption.DEFAULT,
                selectedCustomCategory = CustomCategory.ALL,
                searchQuery = "",
                showFavoritesOnly = false
            )
        }
    }

    fun openFactoryColor(color: FactoryPaintColor) {
        val mfg = catalogRepo.manufacturerById(color.manufacturerId) ?: return
        _uiState.update {
            it.copy(
                activeFormula = ActiveFormula.Factory(color, mfg),
                tweakMultipliers = emptyMap(),
                pouredComponentIds = emptySet()
            )
        }
    }

    fun openCustomRecipe(recipe: CustomEffectRecipe) {
        _uiState.update {
            it.copy(
                activeFormula = ActiveFormula.Custom(recipe),
                tweakMultipliers = emptyMap(),
                pouredComponentIds = emptySet()
            )
        }
    }

    fun closeFormulaDetail() {
        _uiState.update { it.copy(activeFormula = null, showSaveDialog = false, pouredComponentIds = emptySet()) }
    }

    fun selectMixingBank(bank: MixingBank) {
        _uiState.update { it.copy(selectedBank = bank) }
    }

    fun setBatchGrams(grams: Double) {
        _uiState.update { it.copy(batchGrams = grams.coerceIn(BATCH_MIN_GRAMS, BATCH_MAX_GRAMS)) }
    }

    fun setMixUnit(unit: MixUnit) {
        _uiState.update { it.copy(selectedUnit = unit) }
    }

    fun updateTonerTweak(componentId: String, multiplier: Double) {
        _uiState.update { state ->
            val updated = state.tweakMultipliers.toMutableMap()
            updated[componentId] = multiplier.coerceIn(0.5, 2.0)
            state.copy(tweakMultipliers = updated)
        }
    }

    fun resetTweaks() {
        _uiState.update { it.copy(tweakMultipliers = emptyMap()) }
    }

    fun toggleComponentPoured(componentId: String) {
        _uiState.update { state ->
            val updated = state.pouredComponentIds.toMutableSet()
            if (!updated.add(componentId)) {
                updated.remove(componentId)
            }
            state.copy(pouredComponentIds = updated)
        }
    }

    fun clearPouredChecklist() {
        _uiState.update { it.copy(pouredComponentIds = emptySet()) }
    }

    fun openProSheet(reason: ProFeatureReason) {
        _uiState.update { it.copy(proSheetReason = reason) }
    }

    fun dismissProSheet() {
        _uiState.update { it.copy(proSheetReason = null) }
    }

    fun openSaveDialog() {
        _uiState.update { it.copy(showSaveDialog = true) }
    }

    fun dismissSaveDialog() {
        _uiState.update { it.copy(showSaveDialog = false) }
    }

    fun clampBatchForTier(grams: Double, isPro: Boolean): Double {
        val max = ProAccessPolicy.maxBatchGrams(isPro)
        return grams.coerceIn(BATCH_MIN_GRAMS, max)
    }

    fun ensureTierFriendlyBank(isPro: Boolean) {
        if (!isPro && !ProAccessPolicy.isBankUnlocked(_uiState.value.selectedBank, isPro = false)) {
            _uiState.update { it.copy(selectedBank = MixingBank.PPG_DMD) }
        }
        if (!isPro && !ProAccessPolicy.isBatchAllowed(_uiState.value.batchGrams, isPro = false)) {
            _uiState.update { it.copy(batchGrams = ProAccessPolicy.FREE_MAX_BATCH_GRAMS) }
        }
    }

    fun computeActiveSummary(state: CoatLabUiState): ComputedBatchSummary? {
        return when (val formula = state.activeFormula) {
            is ActiveFormula.Factory -> MixingCalculatorEngine.compute(
                components = formula.color.components,
                bank = state.selectedBank,
                batchGrams = state.batchGrams,
                tweakMultipliers = state.tweakMultipliers,
                reducerPartsPerBase = formula.color.reducerPartsPerBase,
                hardenerPartsPerBase = 0.0,
                baseFaceHex = formula.color.faceHex,
                baseFlopHex = formula.color.flopHex,
                baseHighlightHex = formula.color.highlightHex,
                useBankCodes = true
            )
            is ActiveFormula.Custom -> MixingCalculatorEngine.compute(
                components = formula.recipe.components,
                bank = state.selectedBank,
                batchGrams = state.batchGrams,
                tweakMultipliers = state.tweakMultipliers,
                reducerPartsPerBase = formula.recipe.reducerPartsPerBase,
                hardenerPartsPerBase = formula.recipe.hardenerPartsPerBase,
                baseFaceHex = formula.recipe.faceHex,
                baseFlopHex = formula.recipe.flopHex,
                baseHighlightHex = formula.recipe.highlightHex,
                useBankCodes = false
            )
            null -> null
        }
    }

    fun saveCurrentMix(title: String, vehicleOrNote: String, onSaved: () -> Unit) {
        val state = _uiState.value
        val formula = state.activeFormula ?: return
        val summary = computeActiveSummary(state) ?: return

        val entity = when (formula) {
            is ActiveFormula.Factory -> SavedMixEntity(
                title = title.trim().ifBlank { "${formula.manufacturer.name} ${formula.color.name}" },
                vehicleOrNote = vehicleOrNote.trim(),
                sourceType = "FACTORY",
                sourceId = formula.color.id,
                sourceCode = formula.color.oemCode,
                sourceColorName = "${formula.manufacturer.name} · ${formula.color.name}",
                mixingBankName = state.selectedBank.name,
                batchGrams = state.batchGrams,
                unitName = state.selectedUnit.name,
                rtsTotalGrams = summary.readyToSprayTotalGrams,
                previewFaceHex = summary.previewFaceHex,
                previewFlopHex = summary.previewFlopHex,
                tweaksSerialized = MixingCalculatorEngine.serializeTweaks(state.tweakMultipliers),
                isModified = summary.isModified
            )
            is ActiveFormula.Custom -> SavedMixEntity(
                title = title.trim().ifBlank { "${formula.recipe.brand} ${formula.recipe.name}" },
                vehicleOrNote = vehicleOrNote.trim(),
                sourceType = "CUSTOM",
                sourceId = formula.recipe.id,
                sourceCode = formula.recipe.productCode,
                sourceColorName = "${formula.recipe.brand} · ${formula.recipe.name}",
                mixingBankName = state.selectedBank.name,
                batchGrams = state.batchGrams,
                unitName = state.selectedUnit.name,
                rtsTotalGrams = summary.readyToSprayTotalGrams,
                previewFaceHex = summary.previewFaceHex,
                previewFlopHex = summary.previewFlopHex,
                tweaksSerialized = MixingCalculatorEngine.serializeTweaks(state.tweakMultipliers),
                isModified = summary.isModified
            )
        }

        viewModelScope.launch {
            savedRepo.saveMix(entity)
            _uiState.update { it.copy(showSaveDialog = false) }
            onSaved()
        }
    }

    fun resolveFinishType(sourceType: String, sourceId: String): FinishType {
        return if (sourceType == "FACTORY") {
            catalogRepo.factoryColorById(sourceId)?.finishType ?: FinishType.METALLIC
        } else {
            catalogRepo.customRecipeById(sourceId)?.finishType ?: FinishType.KANDY
        }
    }

    fun reopenSavedMix(mix: SavedMixEntity, onMissingSource: () -> Unit = {}) {
        val bank = MixingBank.entries.find { it.name == mix.mixingBankName } ?: MixingBank.PPG_DMD
        val unit = MixUnit.entries.find { it.name == mix.unitName } ?: MixUnit.GRAMS
        val tweaks = MixingCalculatorEngine.deserializeTweaks(mix.tweaksSerialized)

        if (mix.sourceType == "FACTORY") {
            val color = catalogRepo.factoryColorById(mix.sourceId)
            val mfg = color?.let { catalogRepo.manufacturerById(it.manufacturerId) }
            if (color == null || mfg == null) {
                onMissingSource()
                return
            }
            _uiState.update {
                it.copy(
                    activeTab = AppTab.WORKBENCH,
                    workbenchMode = WorkbenchMode.FACTORY,
                    activeFormula = ActiveFormula.Factory(color, mfg),
                    selectedBank = bank,
                    selectedUnit = unit,
                    batchGrams = mix.batchGrams.coerceIn(BATCH_MIN_GRAMS, BATCH_MAX_GRAMS),
                    tweakMultipliers = tweaks,
                    pouredComponentIds = emptySet()
                )
            }
        } else {
            val recipe = catalogRepo.customRecipeById(mix.sourceId)
            if (recipe == null) {
                onMissingSource()
                return
            }
            _uiState.update {
                it.copy(
                    activeTab = AppTab.CUSTOM_FX,
                    workbenchMode = WorkbenchMode.CUSTOM,
                    activeFormula = ActiveFormula.Custom(recipe),
                    selectedBank = bank,
                    selectedUnit = unit,
                    batchGrams = mix.batchGrams.coerceIn(BATCH_MIN_GRAMS, BATCH_MAX_GRAMS),
                    tweakMultipliers = tweaks,
                    pouredComponentIds = emptySet()
                )
            }
        }
    }

    fun duplicateSavedMix(mix: SavedMixEntity, onDuplicated: () -> Unit = {}) {
        val copyEntity = mix.copy(
            id = 0,
            title = "${mix.title} (Copy)",
            createdAt = System.currentTimeMillis()
        )
        viewModelScope.launch {
            savedRepo.saveMix(copyEntity)
            onDuplicated()
        }
    }

    fun deleteSavedMix(mix: SavedMixEntity) {
        viewModelScope.launch {
            savedRepo.deleteMix(mix.id)
            _uiState.update { it.copy(lastDeletedMix = mix) }
        }
    }

    fun undoDeleteMix() {
        val deleted = _uiState.value.lastDeletedMix ?: return
        viewModelScope.launch {
            savedRepo.saveMix(deleted.copy(id = 0))
            _uiState.update { it.copy(lastDeletedMix = null) }
        }
    }

    fun clearLastDeleted() {
        _uiState.update { it.copy(lastDeletedMix = null) }
    }

    fun startEditingSavedMix(mix: SavedMixEntity) {
        _uiState.update { it.copy(editingSavedMix = mix) }
    }

    fun dismissEditSavedMix() {
        _uiState.update { it.copy(editingSavedMix = null) }
    }

    fun updateSavedMixMeta(id: Long, title: String, note: String) {
        val cleanTitle = title.trim()
        if (cleanTitle.isEmpty()) {
            _uiState.update { it.copy(editingSavedMix = null) }
            return
        }
        viewModelScope.launch {
            savedRepo.updateMixMeta(id, cleanTitle, note.trim())
            _uiState.update { it.copy(editingSavedMix = null) }
        }
    }

    fun toggleFavorite(itemId: String, sourceType: String) {
        val currentlyFav = favoriteIds.value.contains(itemId)
        viewModelScope.launch {
            savedRepo.toggleFavorite(itemId, sourceType, currentlyFav)
        }
    }

    fun buildShareTextForSaved(mix: SavedMixEntity): String {
        val bank = MixingBank.entries.find { it.name == mix.mixingBankName } ?: MixingBank.PPG_DMD
        val unit = MixUnit.entries.find { it.name == mix.unitName } ?: MixUnit.GRAMS
        val tweaks = MixingCalculatorEngine.deserializeTweaks(mix.tweaksSerialized)
        return if (mix.sourceType == "FACTORY") {
            val color = catalogRepo.factoryColorById(mix.sourceId) ?: return mix.title
            val mfg = catalogRepo.manufacturerById(color.manufacturerId) ?: return mix.title
            val summary = MixingCalculatorEngine.compute(
                color.components, bank, mix.batchGrams, tweaks,
                color.reducerPartsPerBase, 0.0,
                color.faceHex, color.flopHex, color.highlightHex, true
            )
            "JOB: ${mix.title}\n${if (mix.vehicleOrNote.isNotBlank()) "NOTE: ${mix.vehicleOrNote}\n" else ""}\n" +
                MixingCalculatorEngine.buildFactoryShareText(mfg.name, color, bank, unit, summary)
        } else {
            val recipe = catalogRepo.customRecipeById(mix.sourceId) ?: return mix.title
            val summary = MixingCalculatorEngine.compute(
                recipe.components, bank, mix.batchGrams, tweaks,
                recipe.reducerPartsPerBase, recipe.hardenerPartsPerBase,
                recipe.faceHex, recipe.flopHex, recipe.highlightHex, false
            )
            "JOB: ${mix.title}\n${if (mix.vehicleOrNote.isNotBlank()) "NOTE: ${mix.vehicleOrNote}\n" else ""}\n" +
                MixingCalculatorEngine.buildCustomShareText(recipe, unit, summary)
        }
    }

    class Factory(
        private val catalogRepo: PaintCatalogRepository,
        private val savedRepo: SavedMixRepository
    ) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            return CoatLabViewModel(catalogRepo, savedRepo) as T
        }
    }
}
