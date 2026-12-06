
package com.lowestm3e.pokevalue.data.repository

import com.lowestm3e.pokevalue.data.local.CardDao
import com.lowestm3e.pokevalue.data.local.CardEntity
import com.lowestm3e.pokevalue.data.local.CollectionDao
import com.lowestm3e.pokevalue.data.local.CollectionEntity
import kotlinx.coroutines.flow.Flow

class PokeValueRepository(
    private val cardDao: CardDao,
    private val collectionDao: CollectionDao
) {

    // Cards
    val allCards: Flow<List<CardEntity>> =
        cardDao.getAllCards()

    suspend fun insertCard(card: CardEntity) {
        cardDao.insertCard(card)
    }

    suspend fun updateCard(card: CardEntity) {
        cardDao.updateCard(card)
    }

    suspend fun deleteCard(card: CardEntity) {
        cardDao.deleteCard(card)
    }

    // Collection
    val collection: Flow<List<CollectionEntity>> =
        collectionDao.getCollection()

    suspend fun addToCollection(item: CollectionEntity) {
        collectionDao.addToCollection(item)
    }

    suspend fun updateCollectionItem(item: CollectionEntity) {
        collectionDao.updateCollectionItem(item)
    }

    suspend fun removeFromCollection(item: CollectionEntity) {
        collectionDao.removeFromCollection(item)
    }
}
