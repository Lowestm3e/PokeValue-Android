
package com.lowestm3e.pokevalue.data.local

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(
    entities = [
        CardEntity::class,
        CollectionEntity::class
    ],
    version = 1,
    exportSchema = true
)
abstract class PokeValueDatabase : RoomDatabase() {

    abstract fun cardDao(): CardDao

    abstract fun collectionDao(): CollectionDao

}
