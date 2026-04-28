package com.example.cc.data.remote

import com.example.cc.data.local.Item
import com.google.firebase.firestore.FirebaseFirestore

class FirebaseRepository {

    private val db = FirebaseFirestore.getInstance()

    fun addItem(item: Item) {
        db.collection("items").add(
            mapOf(
                "name" to item.name,
                "price" to item.price,
                "quantity" to item.quantity
            )
        )
    }
}