package com.example.ui

import android.app.Activity
import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AutoAwesome
import androidx.compose.material.icons.outlined.Bookmarks
import androidx.compose.material.icons.outlined.Tune
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Bookmarks
import androidx.compose.material.icons.rounded.Tune
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.NavigationRailItemDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.SnackbarResult
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.data.billing.BillingManager
import com.example.domain.MixingCalculatorEngine
import com.example.domain.ProAccessPolicy
import com.example.domain.ProFeatureReason
import com.example.ui.screens.CoatLabProSheet
import com.example.ui.screens.CustomFxScreen
import com.example.ui.screens.FormulaMixerScreen
import com.example.ui.screens.SavedMixesScreen
import com.example.ui.screens.WorkbenchScreen
import kotlinx.coroutines.launch

private data class NavDest(
    val tab: AppTab,
    val icon: ImageVector,
    val selectedIcon: ImageVector,
    val tag: String
)

private val navDestinations = listOf(
    NavDest(AppTab.WORKBENCH, Icons.Outlined.Tune, Icons.Rounded.Tune, "nav_workbench"),
    NavDest(AppTab.CUSTOM_FX, Icons.Outlined.AutoAwesome, Icons.Rounded.AutoAwesome, "nav_custom_fx"),
    NavDest(AppTab.SAVED, Icons.Outlined.Bookmarks, Icons.Rounded.Bookmarks, "nav_saved")
)

@Composable
fun CoatLabApp(
    viewModel: CoatLabViewModel,
    billingManager: BillingManager,
    activity: Activity
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val billingState by billingManager.state.collectAsStateWithLifecycle()
    val isPro = billingState.isPro
    val factoryColors by viewModel.filteredFactoryColors.collectAsStateWithLifecycle()
    val customRecipes by viewModel.filteredCustomRecipes.collectAsStateWithLifecycle()
    val savedMixes by viewModel.filteredSavedMixes.collectAsStateWithLifecycle()
    val allSavedMixes by viewModel.savedMixes.collectAsStateWithLifecycle()
    val bookmarkedFactory by viewModel.bookmarkedFactoryColors.collectAsStateWithLifecycle()
    val bookmarkedCustom by viewModel.bookmarkedCustomRecipes.collectAsStateWithLifecycle()
    val favoriteIds by viewModel.favoriteIds.collectAsStateWithLifecycle()

    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()
    val context = LocalContext.current

    LaunchedEffect(isPro) {
        viewModel.ensureTierFriendlyBank(isPro)
    }

    // Handle Undo snackbar after deleting a mix
    LaunchedEffect(uiState.lastDeletedMix) {
        val deleted = uiState.lastDeletedMix ?: return@LaunchedEffect
        val result = snackbarHostState.showSnackbar(
            message = "Deleted \"${deleted.title}\"",
            actionLabel = "Undo",
            duration = SnackbarDuration.Short
        )
        if (result == SnackbarResult.ActionPerformed) {
            viewModel.undoDeleteMix()
        } else {
            viewModel.clearLastDeleted()
        }
    }

    fun shareText(subject: String, body: String) {
        val intent = Intent(Intent.ACTION_SEND).apply {
            type = "text/plain"
            putExtra(Intent.EXTRA_SUBJECT, subject)
            putExtra(Intent.EXTRA_TEXT, body)
        }
        runCatching {
            context.startActivity(Intent.createChooser(intent, "Share CoatLab Formula Sheet"))
        }.onFailure {
            scope.launch {
                snackbarHostState.showSnackbar("No share app available on this device")
            }
        }
    }

    fun copyText(label: String, body: String) {
        val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as? ClipboardManager
        clipboard?.setPrimaryClip(ClipData.newPlainText(label, body))
        scope.launch {
            snackbarHostState.showSnackbar("Formula sheet copied to clipboard")
        }
    }

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val useRail = maxWidth >= 600.dp
        val activeFormula = uiState.activeFormula

        if (activeFormula != null) {
            val summary = remember(
                activeFormula,
                uiState.selectedBank,
                uiState.batchGrams,
                uiState.tweakMultipliers
            ) {
                viewModel.computeActiveSummary(uiState)
            }

            if (summary != null) {
                val isFav = when (activeFormula) {
                    is ActiveFormula.Factory -> favoriteIds.contains(activeFormula.color.id)
                    is ActiveFormula.Custom -> favoriteIds.contains(activeFormula.recipe.id)
                }

                Scaffold(
                    containerColor = MaterialTheme.colorScheme.background,
                    snackbarHost = { SnackbarHost(snackbarHostState) },
                    contentWindowInsets = WindowInsets(0, 0, 0, 0)
                ) { innerPadding ->
                    FormulaMixerScreen(
                        formula = activeFormula,
                        uiState = uiState,
                        summary = summary,
                        isFavorite = isFav,
                        isPro = isPro,
                        onOpenProSheet = { viewModel.openProSheet(it) },
                        onBack = { viewModel.closeFormulaDetail() },
                        onSelectBank = { bank ->
                            if (ProAccessPolicy.isBankUnlocked(bank, isPro)) {
                                viewModel.selectMixingBank(bank)
                            } else {
                                viewModel.openProSheet(ProFeatureReason.MIXING_BANKS)
                            }
                        },
                        onBatchGramsChange = { grams ->
                            viewModel.setBatchGrams(viewModel.clampBatchForTier(grams, isPro))
                        },
                        onSelectUnit = { viewModel.setMixUnit(it) },
                        onTweakChange = { id, mult ->
                            if (isPro) {
                                viewModel.updateTonerTweak(id, mult)
                            } else {
                                viewModel.openProSheet(ProFeatureReason.TONER_TWEAKS)
                            }
                        },
                        onResetTweaks = { viewModel.resetTweaks() },
                        onTogglePoured = { viewModel.toggleComponentPoured(it) },
                        onClearPoured = { viewModel.clearPouredChecklist() },
                        onToggleFavorite = {
                            when (activeFormula) {
                                is ActiveFormula.Factory -> viewModel.toggleFavorite(activeFormula.color.id, "FACTORY")
                                is ActiveFormula.Custom -> viewModel.toggleFavorite(activeFormula.recipe.id, "CUSTOM")
                            }
                        },
                        onOpenSaveDialog = {
                            if (ProAccessPolicy.canSaveNewMix(allSavedMixes.size, isPro)) {
                                viewModel.openSaveDialog()
                            } else {
                                viewModel.openProSheet(ProFeatureReason.UNLIMITED_SAVES)
                            }
                        },
                        onCopyFormula = {
                            val text = when (activeFormula) {
                                is ActiveFormula.Factory -> MixingCalculatorEngine.buildFactoryShareText(
                                    activeFormula.manufacturer.name,
                                    activeFormula.color,
                                    uiState.selectedBank,
                                    uiState.selectedUnit,
                                    summary
                                )
                                is ActiveFormula.Custom -> MixingCalculatorEngine.buildCustomShareText(
                                    activeFormula.recipe,
                                    uiState.selectedUnit,
                                    summary
                                )
                            }
                            copyText("CoatLab Formula", text)
                        },
                        onShareFormula = {
                            val text = when (activeFormula) {
                                is ActiveFormula.Factory -> MixingCalculatorEngine.buildFactoryShareText(
                                    activeFormula.manufacturer.name,
                                    activeFormula.color,
                                    uiState.selectedBank,
                                    uiState.selectedUnit,
                                    summary
                                )
                                is ActiveFormula.Custom -> MixingCalculatorEngine.buildCustomShareText(
                                    activeFormula.recipe,
                                    uiState.selectedUnit,
                                    summary
                                )
                            }
                            shareText("CoatLab Formula Sheet", text)
                        },
                        modifier = Modifier.padding(innerPadding)
                    )
                }

                if (uiState.showSaveDialog) {
                    val defaultTitle = when (activeFormula) {
                        is ActiveFormula.Factory -> "${activeFormula.manufacturer.name} ${activeFormula.color.name}"
                        is ActiveFormula.Custom -> activeFormula.recipe.name
                    }
                    SaveMixDialog(
                        defaultTitle = defaultTitle,
                        isModified = summary.isModified,
                        onDismiss = { viewModel.dismissSaveDialog() },
                        onConfirm = { title, note ->
                            viewModel.saveCurrentMix(title, note) {
                                scope.launch {
                                    snackbarHostState.showSnackbar("Saved to offline booth vault")
                                }
                            }
                        }
                    )
                }
            }
        } else {
            Scaffold(
                containerColor = MaterialTheme.colorScheme.background,
                snackbarHost = { SnackbarHost(snackbarHostState) },
                contentWindowInsets = WindowInsets.statusBars,
                bottomBar = {
                    if (!useRail) {
                        NavigationBar(
                            containerColor = MaterialTheme.colorScheme.surfaceContainerLow,
                            tonalElevation = 0.dp,
                            windowInsets = WindowInsets.navigationBars
                        ) {
                            navDestinations.forEach { dest ->
                                val selected = dest.tab == uiState.activeTab
                                NavigationBarItem(
                                    selected = selected,
                                    onClick = { viewModel.selectTab(dest.tab) },
                                    icon = {
                                        if (dest.tab == AppTab.SAVED && allSavedMixes.isNotEmpty()) {
                                            BadgedBox(
                                                badge = {
                                                    Badge(
                                                        containerColor = MaterialTheme.colorScheme.primary,
                                                        contentColor = MaterialTheme.colorScheme.onPrimary
                                                    ) {
                                                        Text(allSavedMixes.size.toString())
                                                    }
                                                }
                                            ) {
                                                Icon(
                                                    imageVector = if (selected) dest.selectedIcon else dest.icon,
                                                    contentDescription = dest.tab.label
                                                )
                                            }
                                        } else {
                                            Icon(
                                                imageVector = if (selected) dest.selectedIcon else dest.icon,
                                                contentDescription = dest.tab.label
                                            )
                                        }
                                    },
                                    label = { Text(dest.tab.label) },
                                    colors = NavigationBarItemDefaults.colors(
                                        selectedIconColor = MaterialTheme.colorScheme.primary,
                                        selectedTextColor = MaterialTheme.colorScheme.primary,
                                        indicatorColor = MaterialTheme.colorScheme.primaryContainer,
                                        unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                                        unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant
                                    ),
                                    modifier = Modifier.testTag(dest.tag)
                                )
                            }
                        }
                    }
                }
            ) { innerPadding ->
                Row(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding)
                ) {
                    if (useRail) {
                        NavigationRail(
                            containerColor = MaterialTheme.colorScheme.surfaceContainerLow,
                            modifier = Modifier
                                .fillMaxHeight()
                                .windowInsetsPadding(WindowInsets.navigationBars)
                        ) {
                            navDestinations.forEach { dest ->
                                val selected = dest.tab == uiState.activeTab
                                NavigationRailItem(
                                    selected = selected,
                                    onClick = { viewModel.selectTab(dest.tab) },
                                    icon = {
                                        if (dest.tab == AppTab.SAVED && allSavedMixes.isNotEmpty()) {
                                            BadgedBox(
                                                badge = {
                                                    Badge(
                                                        containerColor = MaterialTheme.colorScheme.primary,
                                                        contentColor = MaterialTheme.colorScheme.onPrimary
                                                    ) {
                                                        Text(allSavedMixes.size.toString())
                                                    }
                                                }
                                            ) {
                                                Icon(
                                                    imageVector = if (selected) dest.selectedIcon else dest.icon,
                                                    contentDescription = dest.tab.label
                                                )
                                            }
                                        } else {
                                            Icon(
                                                imageVector = if (selected) dest.selectedIcon else dest.icon,
                                                contentDescription = dest.tab.label
                                            )
                                        }
                                    },
                                    label = { Text(dest.tab.label) },
                                    colors = NavigationRailItemDefaults.colors(
                                        selectedIconColor = MaterialTheme.colorScheme.primary,
                                        selectedTextColor = MaterialTheme.colorScheme.primary,
                                        indicatorColor = MaterialTheme.colorScheme.primaryContainer,
                                        unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                                        unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                )
                            }
                        }
                    }

                    Box(modifier = Modifier.weight(1f).fillMaxHeight()) {
                        AnimatedContent(
                            targetState = uiState.activeTab,
                            transitionSpec = {
                                (fadeIn() + slideInHorizontally { it / 16 }) togetherWith
                                    (fadeOut() + slideOutHorizontally { -it / 16 })
                            },
                            label = "main_tabs"
                        ) { tab ->
                            when (tab) {
                                AppTab.WORKBENCH -> WorkbenchScreen(
                                    uiState = uiState,
                                    manufacturers = viewModel.catalogRepo.manufacturers,
                                    colorCountsByManufacturer = viewModel.colorCountsByManufacturer,
                                    factoryColors = factoryColors,
                                    customRecipes = customRecipes,
                                    totalFactoryCount = viewModel.catalogRepo.factoryColors.size,
                                    favoriteIds = favoriteIds,
                                    isPro = isPro,
                                    onOpenProSheet = { viewModel.openProSheet(ProFeatureReason.GENERAL) },
                                    onSelectMode = { viewModel.selectWorkbenchMode(it) },
                                    onSelectManufacturer = { viewModel.selectManufacturer(it) },
                                    onSelectEra = { viewModel.selectEra(it) },
                                    onSelectSortOption = { viewModel.selectSortOption(it) },
                                    onSelectCustomCategory = { viewModel.selectCustomCategory(it) },
                                    onSearchChange = { viewModel.updateSearchQuery(it) },
                                    onToggleFavoritesOnly = { viewModel.toggleFavoritesOnly() },
                                    onClearFilters = { viewModel.clearFilters() },
                                    onOpenFactoryColor = { viewModel.openFactoryColor(it) },
                                    onOpenCustomRecipe = { recipe ->
                                        if (ProAccessPolicy.isRecipeUnlocked(recipe, isPro)) {
                                            viewModel.openCustomRecipe(recipe)
                                        } else {
                                            viewModel.openProSheet(ProFeatureReason.CUSTOM_FX)
                                        }
                                    },
                                    onToggleFavorite = { id, type -> viewModel.toggleFavorite(id, type) },
                                    manufacturerLookup = { viewModel.catalogRepo.manufacturerById(it) }
                                )

                                AppTab.CUSTOM_FX -> CustomFxScreen(
                                    selectedCategory = uiState.selectedCustomCategory,
                                    searchQuery = uiState.searchQuery,
                                    totalCount = viewModel.catalogRepo.customRecipes.size,
                                    recipes = customRecipes,
                                    favoriteIds = favoriteIds,
                                    isPro = isPro,
                                    onOpenProSheet = { viewModel.openProSheet(ProFeatureReason.CUSTOM_FX) },
                                    onSelectCategory = { viewModel.selectCustomCategory(it) },
                                    onSearchChange = { viewModel.updateSearchQuery(it) },
                                    onClearFilters = { viewModel.clearFilters() },
                                    onOpenRecipe = { recipe ->
                                        if (ProAccessPolicy.isRecipeUnlocked(recipe, isPro)) {
                                            viewModel.openCustomRecipe(recipe)
                                        } else {
                                            viewModel.openProSheet(ProFeatureReason.CUSTOM_FX)
                                        }
                                    },
                                    onToggleFavorite = { id, type -> viewModel.toggleFavorite(id, type) }
                                )

                                AppTab.SAVED -> SavedMixesScreen(
                                    mixes = savedMixes,
                                    totalSavedCount = allSavedMixes.size,
                                    totalTweakedCount = allSavedMixes.count { it.isModified },
                                    bookmarkedFactory = bookmarkedFactory,
                                    bookmarkedCustom = bookmarkedCustom,
                                    favoriteCount = favoriteIds.size,
                                    searchQuery = uiState.savedSearchQuery,
                                    isPro = isPro,
                                    onOpenProSheet = { viewModel.openProSheet(ProFeatureReason.UNLIMITED_SAVES) },
                                    manufacturerLookup = { viewModel.catalogRepo.manufacturerById(it) },
                                    finishTypeLookup = { type, id -> viewModel.resolveFinishType(type, id) },
                                    onSearchChange = { viewModel.updateSavedSearchQuery(it) },
                                    onReopenMix = { mix ->
                                        viewModel.reopenSavedMix(mix) {
                                            scope.launch {
                                                snackbarHostState.showSnackbar("Original catalog entry not found for \"${mix.title}\"")
                                            }
                                        }
                                    },
                                    onEditMix = { viewModel.startEditingSavedMix(it) },
                                    onDuplicateMix = { mix ->
                                        if (ProAccessPolicy.canSaveNewMix(allSavedMixes.size, isPro)) {
                                            viewModel.duplicateSavedMix(mix) {
                                                scope.launch {
                                                    snackbarHostState.showSnackbar("Duplicated \"${mix.title}\"")
                                                }
                                            }
                                        } else {
                                            viewModel.openProSheet(ProFeatureReason.UNLIMITED_SAVES)
                                        }
                                    },
                                    onShareMix = { mix ->
                                        shareText(mix.title, viewModel.buildShareTextForSaved(mix))
                                    },
                                    onDeleteMix = { viewModel.deleteSavedMix(it) },
                                    onOpenFactoryColor = { viewModel.openFactoryColor(it) },
                                    onOpenCustomRecipe = { recipe ->
                                        if (ProAccessPolicy.isRecipeUnlocked(recipe, isPro)) {
                                            viewModel.openCustomRecipe(recipe)
                                        } else {
                                            viewModel.openProSheet(ProFeatureReason.CUSTOM_FX)
                                        }
                                    },
                                    onToggleFavorite = { id, type -> viewModel.toggleFavorite(id, type) },
                                    onGoToWorkbench = { viewModel.selectTab(AppTab.WORKBENCH) }
                                )
                            }
                        }
                    }
                }
            }

            val editingMix = uiState.editingSavedMix
            if (editingMix != null) {
                EditSavedMixDialog(
                    initialTitle = editingMix.title,
                    initialNote = editingMix.vehicleOrNote,
                    onDismiss = { viewModel.dismissEditSavedMix() },
                    onConfirm = { title, note ->
                        viewModel.updateSavedMixMeta(
                            id = editingMix.id,
                            title = title.ifBlank { editingMix.title },
                            note = note
                        )
                        scope.launch {
                            snackbarHostState.showSnackbar("Updated saved mix details")
                        }
                    }
                )
            }
        }

        val proReason = uiState.proSheetReason
        if (proReason != null) {
            CoatLabProSheet(
                billingState = billingState,
                reason = proReason,
                onPurchaseClick = { billingManager.launchProPurchase(activity) },
                onRestoreClick = { billingManager.queryExistingPurchases(userInitiated = true) },
                onRetryStoreClick = { billingManager.startConnection() },
                onDismiss = { viewModel.dismissProSheet() }
            )
        }
    }
}

@Composable
private fun SaveMixDialog(
    defaultTitle: String,
    isModified: Boolean,
    onDismiss: () -> Unit,
    onConfirm: (String, String) -> Unit
) {
    var title by remember { mutableStateOf(defaultTitle) }
    var note by remember { mutableStateOf("") }

    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = MaterialTheme.colorScheme.surfaceContainerHigh,
        shape = RoundedCornerShape(18.dp),
        title = {
            Text(
                text = if (isModified) "Save Tweaked Mix" else "Save Formula to Vault",
                style = MaterialTheme.typography.titleLarge
            )
        },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text(
                    text = "Stored offline on your device with exact bank codes, batch yield, and toner slider settings.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                OutlinedTextField(
                    value = title,
                    onValueChange = { title = it },
                    label = { Text("Job / Mix Name") },
                    singleLine = true,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("save_dialog_title_input")
                )
                OutlinedTextField(
                    value = note,
                    onValueChange = { note = it },
                    label = { Text("Vehicle / Customer / Spray-Out Note") },
                    singleLine = false,
                    maxLines = 2,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        },
        confirmButton = {
            Button(
                onClick = { onConfirm(title, note) },
                modifier = Modifier.testTag("save_dialog_confirm")
            ) {
                Text("Save Offline")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancel")
            }
        }
    )
}

@Composable
private fun EditSavedMixDialog(
    initialTitle: String,
    initialNote: String,
    onDismiss: () -> Unit,
    onConfirm: (String, String) -> Unit
) {
    var title by remember { mutableStateOf(initialTitle) }
    var note by remember { mutableStateOf(initialNote) }

    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = MaterialTheme.colorScheme.surfaceContainerHigh,
        shape = RoundedCornerShape(18.dp),
        title = {
            Text(
                text = "Edit Saved Mix Details",
                style = MaterialTheme.typography.titleLarge
            )
        },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                OutlinedTextField(
                    value = title,
                    onValueChange = { title = it },
                    label = { Text("Job / Mix Name") },
                    singleLine = true,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("edit_dialog_title_input")
                )
                OutlinedTextField(
                    value = note,
                    onValueChange = { note = it },
                    label = { Text("Vehicle / Customer / Spray-Out Note") },
                    singleLine = false,
                    maxLines = 3,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("edit_dialog_note_input")
                )
            }
        },
        confirmButton = {
            Button(
                onClick = { onConfirm(title, note) },
                modifier = Modifier.testTag("edit_dialog_confirm")
            ) {
                Text("Save Changes")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancel")
            }
        }
    )
}
