
package com.lowestm3e.pokevalue

import android.app.Application
import com.lowestm3e.pokevalue.data.local.DatabaseModule
import com.lowestm3e.pokevalue.data.repository.PokeValueRepository

class PokeValueApplication : Application() {

    val database by lazy {
        DatabaseModule.getDatabase(this)
    }

    val repository by lazy {
        PokeValueRepository(
            database.cardDao(),
            database.collectionDao()
        )
    }
}
