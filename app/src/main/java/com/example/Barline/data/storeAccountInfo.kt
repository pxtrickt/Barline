package com.example.barline.auth

import com.google.firebase.database.FirebaseDatabase

class StoreAccountInfo {
    private val database = FirebaseDatabase.getInstance().reference

    fun saveAccountInfo(
        userId: String,
        name: String,
        grade: String,
        email: String,
        onSuccess: () -> Unit,
        onError: (String) -> Unit
    ) {
        val accountData = mapOf(
            "name" to name,
            "grade" to grade,
            "email" to email
        )
        database.child("accounts").child(userId).setValue(accountData)
            .addOnSuccessListener { onSuccess() }
            .addOnFailureListener { e -> onError(e.message ?: "Failed to save account info") }
    }


}
