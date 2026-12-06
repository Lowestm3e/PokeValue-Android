
package com.lowestm3e.pokevalue.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import androidx.room.Delete
import kotlinx.coroutines.flow.Flow

@Dao
interface CollectionDao {

    @Insert
    suspend fun addToCollection(item: CollectionEntity)

    @Query("SELECT * FROM collection")
    fun getCollection(): Flow<List<CollectionEntity>>

    @Update
    suspend fun updateCollectionItem(item: CollectionEntity)

    @Delete
    suspend fun removeFromCollection(item: CollectionEntity)

}
