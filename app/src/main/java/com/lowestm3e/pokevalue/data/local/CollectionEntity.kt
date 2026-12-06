
package com.lowestm3e.pokevalue.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "collection")
data class CollectionEntity(

    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    val cardId: Int,
    val quantity: Int = 1,
    val purchasePrice: Double,
    val dateAdded: Long = System.currentTimeMillis()

)
