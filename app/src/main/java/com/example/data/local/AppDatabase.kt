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

@Entity(tableName = "saved_artworks")
data class SavedArtworkEntity(
    @PrimaryKey val id: String,
    val pageId: String,
    val title: String,
    val categoryId: String,
    val strokesSerialized: String,
    val thumbnailPath: String,
    val isCompleted: Boolean,
    val starsEarned: Int,
    val updatedAt: Long = System.currentTimeMillis()
)

@Dao
interface ArtworkDao {
    @Query("SELECT * FROM saved_artworks ORDER BY updatedAt DESC")
    fun observeAllArtworks(): Flow<List<SavedArtworkEntity>>

    @Query("SELECT * FROM saved_artworks WHERE pageId = :pageId LIMIT 1")
    suspend fun getByPageId(pageId: String): SavedArtworkEntity?

    @Query("SELECT * FROM saved_artworks WHERE id = :id LIMIT 1")
    suspend fun getById(id: String): SavedArtworkEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertArtwork(artwork: SavedArtworkEntity)

    @Query("DELETE FROM saved_artworks WHERE id = :id")
    suspend fun deleteById(id: String)

    @Query("DELETE FROM saved_artworks")
    suspend fun deleteAll()
}

@Database(entities = [SavedArtworkEntity::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun artworkDao(): ArtworkDao

    companion object {
        @Volatile
        private var instance: AppDatabase? = null

        fun getInstance(context: Context): AppDatabase {
            return instance ?: synchronized(this) {
                instance ?: Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "magic_pencil_world.db"
                ).build().also { instance = it }
            }
        }
    }
}

class ArtworkRepository(private val dao: ArtworkDao) {
    val allArtworks: Flow<List<SavedArtworkEntity>> = dao.observeAllArtworks()

    suspend fun getByPageId(pageId: String): SavedArtworkEntity? = dao.getByPageId(pageId)

    suspend fun getById(id: String): SavedArtworkEntity? = dao.getById(id)

    suspend fun saveArtwork(artwork: SavedArtworkEntity) = dao.upsertArtwork(artwork)

    suspend fun deleteArtwork(id: String) = dao.deleteById(id)

    suspend fun clearAll() = dao.deleteAll()
}
