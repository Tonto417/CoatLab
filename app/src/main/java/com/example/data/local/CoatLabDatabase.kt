package com.example.data.local

import android.content.Context
import androidx.room.Dao
import androidx.room.Database
import androidx.room.Entity
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.PrimaryKey
import androidx.room.Query
import androidx.room.Room
import androidx.room.RoomDatabase
import kotlinx.coroutines.flow.Flow

@Entity(tableName = "saved_mixes")
data class SavedMixEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val title: String,
    val vehicleOrNote: String,
    val sourceType: String, // "FACTORY" or "CUSTOM"
    val sourceId: String,
    val sourceCode: String,
    val sourceColorName: String,
    val mixingBankName: String,
    val batchGrams: Double,
    val unitName: String,
    val rtsTotalGrams: Double,
    val previewFaceHex: Long,
    val previewFlopHex: Long,
    val tweaksSerialized: String, // format: "compId=1.25;compId2=0.80"
    val isModified: Boolean,
    val createdAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "favorite_colors")
data class FavoriteColorEntity(
    @PrimaryKey val itemId: String,
    val sourceType: String, // "FACTORY" or "CUSTOM"
    val createdAt: Long = System.currentTimeMillis()
)

@Dao
interface SavedMixDao {
    @Query("SELECT * FROM saved_mixes ORDER BY createdAt DESC")
    fun observeAllMixes(): Flow<List<SavedMixEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertMix(mix: SavedMixEntity): Long

    @Query("DELETE FROM saved_mixes WHERE id = :id")
    suspend fun deleteMixById(id: Long)

    @Query("UPDATE saved_mixes SET title = :title, vehicleOrNote = :note WHERE id = :id")
    suspend fun updateMixMeta(id: Long, title: String, note: String)
}

@Dao
interface FavoriteColorDao {
    @Query("SELECT itemId FROM favorite_colors")
    fun observeFavoriteIds(): Flow<List<String>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun addFavorite(entity: FavoriteColorEntity)

    @Query("DELETE FROM favorite_colors WHERE itemId = :itemId")
    suspend fun removeFavorite(itemId: String)
}

@Database(
    entities = [SavedMixEntity::class, FavoriteColorEntity::class],
    version = 1,
    exportSchema = false
)
abstract class CoatLabDatabase : RoomDatabase() {
    abstract fun savedMixDao(): SavedMixDao
    abstract fun favoriteColorDao(): FavoriteColorDao

    companion object {
        @Volatile
        private var INSTANCE: CoatLabDatabase? = null

        fun getInstance(context: Context): CoatLabDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    CoatLabDatabase::class.java,
                    "coatlab_offline.db"
                ).build().also { INSTANCE = it }
            }
        }
    }
}
