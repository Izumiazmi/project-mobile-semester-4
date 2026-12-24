package com.example.sharehope.model

data class User(
    val id: String = "",
    var name: String = "",
    var email: String = "",
    var phone: String = "",
    var address: String = "",
    var photoUri: String = "",
    val role: String = "donatur" // donatur atau penerima
)

object UserRepository {
    private var currentUser: User? = null

    fun login(role: String) {
        // Simulasi inisialisasi user saat login
        currentUser = if (role == "donatur") {
            User("u1", "Sarah Angelica", "sarah.angel@email.com", "081234567890", "", "", "donatur")
        } else {
            User("p1", "Panti Asuhan Kasih Ibu", "kasih.ibu@email.com", "0899888777", "Jl. Melati No. 123", "", "penerima")
        }
    }

    fun getCurrentUser(): User? = currentUser

    fun updateProfile(name: String, email: String, phone: String, address: String = "", photoUri: String = "") {
        currentUser?.let {
            it.name = name
            it.email = email
            it.phone = phone
            it.address = address
            if (photoUri.isNotEmpty()) it.photoUri = photoUri
        }
    }

    fun logout() {
        currentUser = null
    }
}
