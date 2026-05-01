package com.nimmaguru.app.data.model

enum class UserRole {
    GURU, STUDENT
}

data class User(
    val id: String = "",
    val username: String = "",
    val name: String = "",
    val role: UserRole = UserRole.STUDENT,
    val city: String = "",
    val phone: String = "",
    val email: String = ""
)

data class Mentor(
    val id: String = "",
    val name: String = "",
    val skills: List<String> = emptyList(),
    val location: String = "",
    val freeHours: String = "",
    val rating: Double = 0.0,
    val imageUrl: String = ""
)

data class Session(
    val id: String = "",
    val mentorId: String = "",
    val mentorName: String = "",
    val title: String = "",
    val location: String = "Samudaya Bhavana",
    val date: String = "", // YYYY-MM-DD format
    val time: String = ""
)

data class Appreciation(
    val id: String = "",
    val mentorId: String = "",
    val mentorName: String = "",
    val studentName: String = "",
    val note: String = ""
)
