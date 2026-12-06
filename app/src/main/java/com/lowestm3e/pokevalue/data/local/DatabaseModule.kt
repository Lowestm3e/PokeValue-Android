
package com.lowestm3e.pokevalue.data.local

import android.content.Context
import androidx.room.Room

object DatabaseModule {

    @Volatile
    private var INSTANCE: PokeValueDatabase? = null

    fun getDatabase (context: Context): PokeValueDatabase {
        return INSTANCE ?: synchronized(this) {
            val instance = Room.databaseBuilder(
                context.applicationContext,
                PokeValueDatabase::class.java,
                "pokevalue_database"
            ).build()

            INSTANCE = instance
            instance
        }
    }
}
