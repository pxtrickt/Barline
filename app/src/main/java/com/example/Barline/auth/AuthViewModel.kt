package com.example.barline.auth

import androidx.lifecycle.ViewModel
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import com.example.Barline.pages.accountInfo
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.FirebaseDatabase

class AuthViewModel : ViewModel() {
    private val auth = FirebaseAuth.getInstance()
    private val db = FirebaseDatabase.getInstance().getReference("users")

    var email by mutableStateOf("")
        private set
    var password by mutableStateOf("")
        private set
    var isLoading by mutableStateOf(false)
        private set
    var errorMessage by mutableStateOf<String?>(null)
        private set

    var name by mutableStateOf("")
        private set
    var grade by mutableStateOf("")
        private set

    var instrument by mutableStateOf("")
        private set

    fun onNameChange(value: String) {
        name = value
    }

    fun onGradeChange(value: String) {
        grade = value
    }

    fun onInstrumentChange(value: String) {
        instrument = value
    }

    fun onEmailChange(value: String) { email = value }
    fun onPasswordChange(value: String) { password = value }
    fun clearError() { errorMessage = null }

    fun signIn(onSuccess: () -> Unit) {
        if (!validate()) return
        isLoading = true
        auth.signInWithEmailAndPassword(email, password)
            .addOnSuccessListener { isLoading = false; onSuccess() }
            .addOnFailureListener { isLoading = false; errorMessage = it.message }
    }

    fun createAccount(onSuccess: () -> Unit) {
        if (!validate()) return
        isLoading = true
        auth.createUserWithEmailAndPassword(email, password)
            .addOnSuccessListener { isLoading = false; onSuccess() }
            .addOnFailureListener { isLoading = false; errorMessage = it.message }
    }

    fun saveProfile(onSuccess: () -> Unit) {
        if (!validateStore()) return

        val currentUser = auth.currentUser
        if (currentUser == null) {
            errorMessage = "No signed-in user found"
            return
        }

        isLoading = true

    }

    private fun validate(): Boolean {
        if (email.isBlank() || password.isBlank()) {
            errorMessage = "Please enter email and password"
            return false
        }
        return true
    }


    private fun validateStore(): Boolean {
        if (name.isBlank() || grade.isBlank() || instrument.isBlank()) {
            errorMessage = "Please enter email and password"
            return false
        }
        return true
    }


}
