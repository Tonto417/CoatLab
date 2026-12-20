package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material.icons.outlined.Clear
import androidx.compose.material.icons.outlined.ContentCopy
import androidx.compose.material.icons.outlined.DeleteOutline
import androidx.compose.material.icons.outlined.Edit
import androidx.compose.material.icons.outlined.Inventory2
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material.icons.outlined.Share
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material3.Button
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.local.SavedMixEntity
import com.example.data.model.CustomEffectRecipe
import com.example.data.model.FactoryPaintColor
import com.example.data.model.FinishType
import com.example.data.model.Manufacturer
import com.example.data.model.MixUnit
import com.example.data.model.MixingBank
import com.example.domain.MixingCalculatorEngine
import com.example.ui.components.ClearcoatSwatch
import com.example.ui.components.FinishBadgeChip
import com.example.ui.theme.MonoCodeBadgeStyle
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

private enum class VaultTab(val label: String) {
    SAVED_BLENDS("Saved Blends"),
    BOOKMARKS("Bookmarks")
}

@Composable
fun SavedMixesScreen(
    mixes: List<SavedMixEntity>,
    totalSavedCount: Int,
    totalTweakedCount: Int,
    bookmarkedFactory: List<FactoryPaintColor>,
    bookmarkedCustom: List<CustomEffectRecipe>,
    favoriteCount: Int,
    searchQuery: String,
    manufacturerLookup: (String) -> Manufacturer?,
    finishTypeLookup: (String, String) -> FinishType,
    onSearchChange: (String) -> Unit,
    onReopenMix: (SavedMixEntity) -> Unit,
    onEditMix: (SavedMixEntity) -> Unit,
    onDuplicateMix: (SavedMixEntity) -> Unit,
    onShareMix: (SavedMixEntity) -> Unit,
    onDeleteMix: (SavedMixEntity) -> Unit,
    onOpenFactoryColor: (FactoryPaintColor) -> Unit,
    onOpenCustomRecipe: (CustomEffectRecipe) -> Unit,
    onToggleFavorite: (String, String) -> Unit,
    onGoToWorkbench: () -> Unit,
    isPro: Boolean = false,
    onOpenProSheet: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    var activeVaultTab by rememberSaveable { mutableStateOf(VaultTab.SAVED_BLENDS) }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentAlignment = Alignment.TopCenter
    ) {
    LazyColumn(
        modifier = Modifier
            .fillMaxWidth()
            .widthIn(max = 840.dp),
        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 16.dp, bottom = 28.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item(key = "vault_header") {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(
                            text = "OFFLINE BOOTH VAULT",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.tertiary
                        )
                        Text(
                            text = "Saved Mixes",
                            style = MaterialTheme.typography.headlineLarge,
                            color = MaterialTheme.colorScheme.onBackground
                        )
                    }
                    ProBadgePill(
                        isPro = isPro,
                        onClick = onOpenProSheet
                    )
                }

                // Compact Stats Row
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    VaultStatTile(
                        label = if (isPro) "Saved (Pro)" else "Free (${totalSavedCount}/${com.example.domain.ProAccessPolicy.FREE_MAX_SAVED_MIXES})",
                        value = totalSavedCount.toString(),
                        modifier = Modifier.weight(1f)
                    )
                    VaultStatTile(label = "Tweaked", value = totalTweakedCount.toString(), modifier = Modifier.weight(1f))
                    VaultStatTile(label = "Bookmarks", value = favoriteCount.toString(), modifier = Modifier.weight(1f))
                }

                // Segmented Vault Filter Chips
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    VaultTab.entries.forEach { tab ->
                        val selected = tab == activeVaultTab
                        val label = when (tab) {
                            VaultTab.SAVED_BLENDS -> "${tab.label} ($totalSavedCount)"
                            VaultTab.BOOKMARKS -> "${tab.label} ($favoriteCount)"
                        }
                        FilterChip(
                            selected = selected,
                            onClick = { activeVaultTab = tab },
                            label = { Text(label, style = MaterialTheme.typography.labelLarge) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = MaterialTheme.colorScheme.primaryContainer,
                                selectedLabelColor = MaterialTheme.colorScheme.primary
                            ),
                            border = FilterChipDefaults.filterChipBorder(
                                enabled = true,
                                selected = selected,
                                borderColor = MaterialTheme.colorScheme.outlineVariant,
                                selectedBorderColor = MaterialTheme.colorScheme.primary
                            ),
                            modifier = Modifier.testTag("vault_tab_${tab.name.lowercase()}")
                        )
                    }
                }

                if (totalSavedCount > 0 || favoriteCount > 0 || searchQuery.isNotEmpty()) {
                    OutlinedTextField(
                        value = searchQuery,
                        onValueChange = onSearchChange,
                        placeholder = {
                            Text(
                                text = "Search job title, vehicle, or code…",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        },
                        leadingIcon = {
                            Icon(Icons.Outlined.Search, contentDescription = null, tint = MaterialTheme.colorScheme.onSurfaceVariant)
                        },
                        trailingIcon = {
                            if (searchQuery.isNotEmpty()) {
                                IconButton(onClick = { onSearchChange("") }) {
                                    Icon(Icons.Outlined.Clear, contentDescription = "Clear search")
                                }
                            }
                        },
                        singleLine = true,
                        shape = RoundedCornerShape(12.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = MaterialTheme.colorScheme.primary,
                            unfocusedBorderColor = MaterialTheme.colorScheme.outlineVariant,
                            focusedContainerColor = MaterialTheme.colorScheme.surface,
                            unfocusedContainerColor = MaterialTheme.colorScheme.surface
                        ),
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }
        }

        if (activeVaultTab == VaultTab.SAVED_BLENDS) {
            if (mixes.isEmpty()) {
                item(key = "vault_empty") {
                    Surface(
                        shape = RoundedCornerShape(16.dp),
                        color = MaterialTheme.colorScheme.surface,
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 8.dp)
                    ) {
                        Column(
                            modifier = Modifier.padding(28.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(56.dp)
                                    .background(MaterialTheme.colorScheme.surfaceContainerHigh, RoundedCornerShape(14.dp)),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Outlined.Inventory2,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.primary,
                                    modifier = Modifier.size(28.dp)
                                )
                            }
                            Text(
                                text = if (searchQuery.isNotBlank()) "No matching saved mixes" else stringResource(R.string.empty_saved_title),
                                style = MaterialTheme.typography.titleLarge,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = if (searchQuery.isNotBlank()) "Try clearing your search filter." else stringResource(R.string.empty_saved_body),
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Button(onClick = if (searchQuery.isNotBlank()) ({ onSearchChange("") }) else onGoToWorkbench) {
                                Text(if (searchQuery.isNotBlank()) "Clear Search" else stringResource(R.string.action_open_workbench))
                            }
                        }
                    }
                }
            } else {
                items(mixes, key = { it.id }) { mix ->
                    SavedMixCard(
                        mix = mix,
                        finishType = finishTypeLookup(mix.sourceType, mix.sourceId),
                        onReopen = { onReopenMix(mix) },
                        onEdit = { onEditMix(mix) },
                        onDuplicate = { onDuplicateMix(mix) },
                        onShare = { onShareMix(mix) },
                        onDelete = { onDeleteMix(mix) }
                    )
                }
            }
        } else {
            val noBookmarks = bookmarkedFactory.isEmpty() && bookmarkedCustom.isEmpty()
            if (noBookmarks) {
                item(key = "bookmarks_empty") {
                    Surface(
                        shape = RoundedCornerShape(16.dp),
                        color = MaterialTheme.colorScheme.surface,
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 8.dp)
                    ) {
                        Column(
                            modifier = Modifier.padding(28.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(56.dp)
                                    .background(MaterialTheme.colorScheme.surfaceContainerHigh, RoundedCornerShape(14.dp)),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Outlined.BookmarkBorder,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.secondary,
                                    modifier = Modifier.size(28.dp)
                                )
                            }
                            Text(
                                text = if (searchQuery.isNotBlank()) "No matching bookmarks" else "No bookmarked colors yet",
                                style = MaterialTheme.typography.titleLarge,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = if (searchQuery.isNotBlank()) {
                                    "Try clearing your search filter to see all pinned formulas."
                                } else {
                                    "Tap the bookmark icon on any OEM factory code or Custom FX recipe to pin it here for fast access."
                                },
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Button(onClick = if (searchQuery.isNotBlank()) ({ onSearchChange("") }) else onGoToWorkbench) {
                                Text(if (searchQuery.isNotBlank()) "Clear Search" else stringResource(R.string.action_open_workbench))
                            }
                        }
                    }
                }
            } else {
                if (bookmarkedFactory.isNotEmpty()) {
                    item(key = "bm_factory_header") {
                        Text(
                            text = "OEM FACTORY CODES (${bookmarkedFactory.size})",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                    items(bookmarkedFactory, key = { "bm_f_${it.id}" }) { color ->
                        val mfg = manufacturerLookup(color.manufacturerId)
                        FactoryPaintCard(
                            color = color,
                            manufacturerName = mfg?.name ?: color.manufacturerId,
                            isFavorite = true,
                            onClick = { onOpenFactoryColor(color) },
                            onToggleFavorite = { onToggleFavorite(color.id, "FACTORY") }
                        )
                    }
                }
                if (bookmarkedCustom.isNotEmpty()) {
                    item(key = "bm_custom_header") {
                        Text(
                            text = "CUSTOM FX RECIPES (${bookmarkedCustom.size})",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.secondary,
                            modifier = Modifier.padding(top = if (bookmarkedFactory.isNotEmpty()) 6.dp else 0.dp)
                        )
                    }
                    items(bookmarkedCustom, key = { "bm_c_${it.id}" }) { recipe ->
                        CustomEffectCard(
                            recipe = recipe,
                            isFavorite = true,
                            isLocked = !com.example.domain.ProAccessPolicy.isRecipeUnlocked(recipe, isPro),
                            onClick = { onOpenCustomRecipe(recipe) },
                            onToggleFavorite = { onToggleFavorite(recipe.id, "CUSTOM") }
                        )
                    }
                }
            }
        }
    }
    }
}

@Composable
private fun VaultStatTile(label: String, value: String, modifier: Modifier = Modifier) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(12.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Column(modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp)) {
            Text(
                text = value,
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 1
            )
        }
    }
}

@Composable
private fun SavedMixCard(
    mix: SavedMixEntity,
    finishType: FinishType,
    onReopen: () -> Unit,
    onEdit: () -> Unit,
    onDuplicate: () -> Unit,
    onShare: () -> Unit,
    onDelete: () -> Unit
) {
    val unit = MixUnit.entries.find { it.name == mix.unitName } ?: MixUnit.GRAMS
    val bank = MixingBank.entries.find { it.name == mix.mixingBankName } ?: MixingBank.PPG_DMD
    val dateLabel = remember(mix.createdAt) {
        SimpleDateFormat("MMM d, yyyy", Locale.getDefault()).format(Date(mix.createdAt))
    }
    val isCustom = mix.sourceType == "CUSTOM"

    Surface(
        shape = RoundedCornerShape(14.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        modifier = Modifier
            .fillMaxWidth()
            .testTag("saved_mix_card_${mix.id}")
            .clickable(onClick = onReopen)
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                ClearcoatSwatch(
                    faceHex = mix.previewFaceHex,
                    flopHex = mix.previewFlopHex,
                    highlightHex = mix.previewFaceHex,
                    finishType = finishType,
                    sparkleSeed = mix.sourceId.hashCode(),
                    modifier = Modifier
                        .width(56.dp)
                        .height(58.dp)
                )
                Spacer(modifier = Modifier.width(12.dp))
                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(2.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Surface(
                            shape = RoundedCornerShape(5.dp),
                            color = if (isCustom) MaterialTheme.colorScheme.secondaryContainer else MaterialTheme.colorScheme.primaryContainer
                        ) {
                            Text(
                                text = mix.sourceCode,
                                style = MonoCodeBadgeStyle,
                                color = if (isCustom) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.primary,
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp),
                                maxLines = 1
                            )
                        }
                        if (mix.isModified) {
                            FinishBadgeChip(
                                label = "TWEAKED",
                                accentColor = MaterialTheme.colorScheme.secondary
                            )
                        }
                    }
                    Text(
                        text = mix.title,
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onSurface,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Text(
                        text = mix.sourceColorName,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    if (mix.vehicleOrNote.isNotBlank()) {
                        Text(
                            text = mix.vehicleOrNote,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.85f),
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "${bank.shortLabel} · Base ${MixingCalculatorEngine.formatAmount(mix.batchGrams, unit)}",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = "RTS ${MixingCalculatorEngine.formatAmount(mix.rtsTotalGrams, unit)} · $dateLabel",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.tertiary,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        IconButton(
                            onClick = onEdit,
                            modifier = Modifier.testTag("edit_saved_mix_${mix.id}")
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.Edit,
                                contentDescription = "Edit job title and note",
                                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.size(19.dp)
                            )
                        }
                        IconButton(
                            onClick = onDuplicate,
                            modifier = Modifier.testTag("duplicate_saved_mix_${mix.id}")
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.ContentCopy,
                                contentDescription = "Duplicate saved mix",
                                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                        IconButton(onClick = onShare) {
                            Icon(
                                imageVector = Icons.Outlined.Share,
                                contentDescription = stringResource(R.string.cd_share_mix),
                                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.size(19.dp)
                            )
                        }
                        IconButton(onClick = onDelete) {
                            Icon(
                                imageVector = Icons.Outlined.DeleteOutline,
                                contentDescription = stringResource(R.string.cd_delete_mix),
                                tint = MaterialTheme.colorScheme.error,
                                modifier = Modifier.size(19.dp)
                            )
                        }
                    }
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = MaterialTheme.colorScheme.primaryContainer,
                        modifier = Modifier
                            .minimumInteractiveComponentSize()
                            .height(40.dp)
                            .clickable(onClick = onReopen)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.padding(horizontal = 12.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.PlayArrow,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(16.dp)
                            )
                            Text(
                                text = "Open",
                                style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                                color = MaterialTheme.colorScheme.primary
                            )
                        }
                }
            }
        }
    }
}
