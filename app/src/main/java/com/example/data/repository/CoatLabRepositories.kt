package com.example.data.repository

import com.example.data.catalog.CustomEffectsCatalog
import com.example.data.catalog.FactoryPaintCatalog
import com.example.data.local.FavoriteColorDao
import com.example.data.local.FavoriteColorEntity
import com.example.data.local.SavedMixDao
import com.example.data.local.SavedMixEntity
import com.example.data.model.CustomEffectRecipe
import com.example.data.model.FactoryPaintColor
import com.example.data.model.Manufacturer
import kotlinx.coroutines.flow.Flow

class PaintCatalogRepository {
    val manufacturers: List<Manufacturer> = FactoryPaintCatalog.manufacturers
    val factoryColors: List<FactoryPaintColor> = FactoryPaintCatalog.colors
    val customRecipes: List<CustomEffectRecipe> = CustomEffectsCatalog.recipes

    fun manufacturerById(id: String): Manufacturer? = manufacturers.find { it.id == id }
    fun factoryColorById(id: String): FactoryPaintColor? = factoryColors.find { it.id == id }
    fun customRecipeById(id: String): CustomEffectRecipe? = customRecipes.find { it.id == id }
}

class SavedMixRepository(
    private val savedMixDao: SavedMixDao,
    private val favoriteColorDao: FavoriteColorDao
) {
    val savedMixes: Flow<List<SavedMixEntity>> = savedMixDao.observeAllMixes()
    val favoriteIds: Flow<List<String>> = favoriteColorDao.observeFavoriteIds()

    suspend fun saveMix(mix: SavedMixEntity): Long = savedMixDao.insertMix(mix)

    suspend fun deleteMix(id: Long) = savedMixDao.deleteMixById(id)

    suspend fun updateMixMeta(id: Long, title: String, note: String) {
        savedMixDao.updateMixMeta(id, title, note)
    }

    suspend fun toggleFavorite(itemId: String, sourceType: String, currentlyFavorite: Boolean) {
        if (currentlyFavorite) {
            favoriteColorDao.removeFavorite(itemId)
        } else {
            favoriteColorDao.addFavorite(FavoriteColorEntity(itemId = itemId, sourceType = sourceType))
        }
    }
}
