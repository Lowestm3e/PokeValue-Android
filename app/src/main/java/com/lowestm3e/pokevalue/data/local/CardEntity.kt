
package com.lowestm3e.pokevalue.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "cards")
data class CardEntity(

    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    val name: String,
    val setName: String,
    val cardNumber: String,
    val imageUrl: String?,
    val currentPrice: Double

)
