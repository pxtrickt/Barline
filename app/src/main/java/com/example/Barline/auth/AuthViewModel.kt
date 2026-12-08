package com.example.barline.auth

import androidx.lifecycle.ViewModel
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.FirebaseDatabase

class AuthViewModel : ViewModel() {
    private val auth = FirebaseAuth.getInstance()
    private val db = FirebaseDatabase.getInstance().getReference()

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
        if (!validateForSignIn()) return
        isLoading = true
        auth.signInWithEmailAndPassword(email, password)
            .addOnSuccessListener { isLoading = false; onSuccess() }
            .addOnFailureListener { isLoading = false; errorMessage = it.message }
    }

    fun createAccount(onSuccess: () -> Unit) {

        if (!validateForSignUp()) return

        isLoading = true

        auth.createUserWithEmailAndPassword(email, password)
            .addOnSuccessListener { authResult ->
                val userId = authResult.user?.uid
                if (userId != null) {
                    val userData = mapOf(
                        "name" to name,
                        "grade" to grade,
                        "instrument" to instrument,
                        "email" to email
                    )
                    db.child("users").child(userId).setValue(userData)
                        .addOnSuccessListener {
                            isLoading = false
                            onSuccess()
                        }
                        .addOnFailureListener { e ->
                            isLoading = false
                            errorMessage = e.message
                        }
                } else {
                    isLoading = false
                    onSuccess()
                }

            }
            .addOnFailureListener { isLoading = false; errorMessage = it.message }
    }


    private fun validateForSignIn(): Boolean {
        if (email.isBlank() || password.isBlank()) {
            errorMessage = "Please enter email and password"
            return false
        }
        return true
    }

    private fun validateForSignUp(): Boolean {
        if (email.isBlank() || password.isBlank() || name.isBlank() || grade.isBlank() || instrument.isBlank()) {
            errorMessage = "Please fill in all fields"
            return false
        }
        return true
    }
}
