package com.example.cc.data.repository

import com.example.cc.data.local.Item
import com.example.cc.data.local.ItemDao
import com.example.cc.data.remote.FirebaseRepository
import kotlinx.coroutines.flow.Flow

class ItemRepository(
    private val dao: ItemDao,
    private val firebase: FirebaseRepository
) {

    fun getAllItemsStream(): Flow<List<Item>> = dao.getAllItems()

    fun getItemStream(id: Int): Flow<Item?> = dao.getItem(id)

    suspend fun insertItem(item: Item) {
        dao.insert(item)
        firebase.addItem(item)
    }

    suspend fun deleteItem(item: Item) {
        dao.delete(item)
    }

    suspend fun updateItem(item: Item) {
        dao.update(item)
    }
}