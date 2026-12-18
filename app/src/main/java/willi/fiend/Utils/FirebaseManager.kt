package willi.fiend.Utils

import com.google.firebase.database.FirebaseDatabase

class FirebaseManager {
    private val database = FirebaseDatabase.getInstance().reference

    fun sendTestCommand(id: String, message: String) {
        val command = mapOf(
            "id" to id,
            "message" to message,
            "timestamp" to System.currentTimeMillis()
        )
        database.child("commands").child(id).setValue(command)
            .addOnSuccessListener { /* Success */ }
            .addOnFailureListener { /* Error */ }
    }
}
