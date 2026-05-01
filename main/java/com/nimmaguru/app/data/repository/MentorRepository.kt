package com.nimmaguru.app.data.repository

import android.content.Context
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import com.nimmaguru.app.data.model.Appreciation
import com.nimmaguru.app.data.model.Mentor
import com.nimmaguru.app.data.model.Session
import com.nimmaguru.app.data.model.User
import com.nimmaguru.app.data.model.UserRole
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.map

class MentorRepository(context: Context) {
    private val prefs = context.getSharedPreferences("NimmaGuruPrefs", Context.MODE_PRIVATE)
    private val gson = Gson()

    val _users = mutableMapOf<String, String>() // username -> password
    val _userDetails = mutableMapOf<String, User>()
    
    private val _mentors = MutableStateFlow<List<Mentor>>(emptyList())
    private val _sessions = MutableStateFlow<List<Session>>(emptyList())
    private val _appreciations = MutableStateFlow<List<Appreciation>>(emptyList())

    init {
        loadData()
    }

    private fun loadData() {
        // Load Users
        val usersJson = prefs.getString("usersMap", null)
        if (usersJson != null) {
            val type = object : TypeToken<Map<String, String>>() {}.type
            _users.putAll(gson.fromJson(usersJson, type))
        } else {
            _users["guru"] = "1234"
            _users["student"] = "1234"
        }

        val detailsJson = prefs.getString("userDetailsMap", null)
        if (detailsJson != null) {
            val type = object : TypeToken<Map<String, User>>() {}.type
            _userDetails.putAll(gson.fromJson(detailsJson, type))
        } else {
            _userDetails["guru"] = User("1", "guru", "Demo Guru", UserRole.GURU, "Bangalore", "12345", "guru@a.com")
            _userDetails["student"] = User("2", "student", "Demo Student", UserRole.STUDENT, "Bangalore", "12345", "stu@a.com")
        }

        // Load Sessions
        val sessionsJson = prefs.getString("sessionsList", null)
        if (sessionsJson != null) {
            val type = object : TypeToken<List<Session>>() {}.type
            _sessions.value = gson.fromJson(sessionsJson, type)
        } else {
            _sessions.value = listOf(
            Session("gen_1", "m6", "Kiran Gowda", "Carpentry Masterclass", "Samudaya Bhavana", "2026-06-13", "08:00 AM"),
            Session("gen_2", "m4", "Ashok Master", "Kannada Masterclass", "Samudaya Bhavana", "2026-06-08", "01:00 PM"),
            Session("gen_3", "m3", "Dr. Prakash", "Classical Dance Masterclass", "Samudaya Bhavana", "2026-05-09", "08:00 AM"),
            Session("gen_4", "m6", "Kiran Gowda", "Carpentry Masterclass", "Samudaya Bhavana", "2026-05-18", "10:00 AM"),
            Session("gen_5", "m2", "Sita Devi", "Math Masterclass", "Samudaya Bhavana", "2026-06-07", "04:00 PM"),
            Session("gen_6", "m6", "Kiran Gowda", "Biology Masterclass", "Samudaya Bhavana", "2026-05-19", "10:00 AM"),
            Session("gen_7", "m5", "Padmavati", "Chemistry Masterclass", "Samudaya Bhavana", "2026-06-10", "03:00 PM"),
            Session("gen_8", "m4", "Ashok Master", "Math Masterclass", "Samudaya Bhavana", "2026-05-15", "01:00 PM"),
            Session("gen_9", "m3", "Dr. Prakash", "Woodwork Masterclass", "Samudaya Bhavana", "2026-05-25", "10:00 AM"),
            Session("gen_10", "m6", "Kiran Gowda", "Plumbing Masterclass", "Samudaya Bhavana", "2026-05-12", "05:00 PM"),
            Session("gen_11", "m4", "Ashok Master", "Classical Dance Masterclass", "Samudaya Bhavana", "2026-06-09", "01:00 PM"),
            Session("gen_12", "m3", "Dr. Prakash", "Gardening Masterclass", "Samudaya Bhavana", "2026-06-03", "04:00 PM"),
            Session("gen_13", "m6", "Kiran Gowda", "Classical Dance Masterclass", "Samudaya Bhavana", "2026-05-18", "10:00 AM"),
            Session("gen_14", "m6", "Kiran Gowda", "Math Masterclass", "Samudaya Bhavana", "2026-06-04", "10:00 AM"),
            Session("gen_15", "m4", "Ashok Master", "Classical Dance Masterclass", "Samudaya Bhavana", "2026-05-11", "08:00 AM"),
            Session("gen_16", "m4", "Ashok Master", "Chemistry Masterclass", "Samudaya Bhavana", "2026-06-05", "12:00 PM"),
            Session("gen_17", "m3", "Dr. Prakash", "Chemistry Masterclass", "Samudaya Bhavana", "2026-05-25", "11:00 AM"),
            Session("gen_18", "m6", "Kiran Gowda", "English Masterclass", "Samudaya Bhavana", "2026-05-12", "09:00 AM"),
            Session("gen_19", "m6", "Kiran Gowda", "Biology Masterclass", "Samudaya Bhavana", "2026-06-09", "08:00 AM"),
            Session("gen_20", "m1", "Ramesh Kumar", "Kannada Masterclass", "Samudaya Bhavana", "2026-06-02", "09:00 AM"),
            Session("gen_21", "m4", "Ashok Master", "Gardening Masterclass", "Samudaya Bhavana", "2026-06-01", "10:00 AM"),
            Session("gen_22", "m4", "Ashok Master", "Plumbing Masterclass", "Samudaya Bhavana", "2026-05-11", "04:00 PM"),
            Session("gen_23", "m3", "Dr. Prakash", "Carpentry Masterclass", "Samudaya Bhavana", "2026-05-31", "03:00 PM"),
            Session("gen_24", "m4", "Ashok Master", "Kannada Masterclass", "Samudaya Bhavana", "2026-06-05", "05:00 PM"),
            Session("gen_25", "m2", "Sita Devi", "Math Masterclass", "Samudaya Bhavana", "2026-05-27", "09:00 AM"),
            Session("gen_26", "m3", "Dr. Prakash", "Math Masterclass", "Samudaya Bhavana", "2026-05-30", "04:00 PM"),
            Session("gen_27", "m1", "Ramesh Kumar", "Chemistry Masterclass", "Samudaya Bhavana", "2026-06-03", "12:00 PM"),
            Session("gen_28", "m1", "Ramesh Kumar", "Math Masterclass", "Samudaya Bhavana", "2026-05-22", "03:00 PM"),
            Session("gen_29", "m2", "Sita Devi", "Gardening Masterclass", "Samudaya Bhavana", "2026-05-26", "03:00 PM"),
            Session("gen_30", "m6", "Kiran Gowda", "Math Masterclass", "Samudaya Bhavana", "2026-05-10", "01:00 PM"),
            Session("gen_31", "m5", "Padmavati", "Pottery Masterclass", "Samudaya Bhavana", "2026-05-24", "10:00 AM"),
            Session("gen_32", "m5", "Padmavati", "Gardening Masterclass", "Samudaya Bhavana", "2026-06-11", "09:00 AM"),
            Session("gen_33", "m6", "Kiran Gowda", "Physics Masterclass", "Samudaya Bhavana", "2026-05-29", "01:00 PM"),
            Session("gen_34", "m5", "Padmavati", "Carpentry Masterclass", "Samudaya Bhavana", "2026-05-23", "08:00 AM"),
            Session("gen_35", "m1", "Ramesh Kumar", "Math Masterclass", "Samudaya Bhavana", "2026-05-26", "01:00 PM"),
            Session("gen_36", "m6", "Kiran Gowda", "Carpentry Masterclass", "Samudaya Bhavana", "2026-06-09", "08:00 AM"),
            Session("gen_37", "m4", "Ashok Master", "Math Masterclass", "Samudaya Bhavana", "2026-06-11", "06:00 PM"),
            Session("gen_38", "m2", "Sita Devi", "Woodwork Masterclass", "Samudaya Bhavana", "2026-06-08", "11:00 AM"),
            Session("gen_39", "m5", "Padmavati", "English Masterclass", "Samudaya Bhavana", "2026-05-31", "09:00 AM"),
            Session("gen_40", "m4", "Ashok Master", "Math Masterclass", "Samudaya Bhavana", "2026-06-04", "11:00 AM"),
            Session("gen_41", "m6", "Kiran Gowda", "Math Masterclass", "Samudaya Bhavana", "2026-06-14", "06:00 PM"),
            Session("gen_42", "m4", "Ashok Master", "Baking Masterclass", "Samudaya Bhavana", "2026-06-04", "05:00 PM"),
            Session("gen_43", "m5", "Padmavati", "Baking Masterclass", "Samudaya Bhavana", "2026-06-10", "03:00 PM"),
            Session("gen_44", "m4", "Ashok Master", "Woodwork Masterclass", "Samudaya Bhavana", "2026-06-14", "05:00 PM"),
            Session("gen_45", "m6", "Kiran Gowda", "Carpentry Masterclass", "Samudaya Bhavana", "2026-06-14", "05:00 PM"),
            Session("gen_46", "m3", "Dr. Prakash", "Kannada Masterclass", "Samudaya Bhavana", "2026-05-31", "01:00 PM"),
            Session("gen_47", "m4", "Ashok Master", "Biology Masterclass", "Samudaya Bhavana", "2026-05-24", "02:00 PM"),
            Session("gen_48", "m3", "Dr. Prakash", "Pottery Masterclass", "Samudaya Bhavana", "2026-05-20", "05:00 PM"),
            Session("gen_49", "m5", "Padmavati", "History Masterclass", "Samudaya Bhavana", "2026-05-29", "04:00 PM"),
            Session("gen_50", "m3", "Dr. Prakash", "Classical Dance Masterclass", "Samudaya Bhavana", "2026-05-29", "10:00 AM"),
            Session("gen_51", "m6", "Kiran Gowda", "English Masterclass", "Samudaya Bhavana", "2026-05-30", "03:00 PM"),
            Session("gen_52", "m3", "Dr. Prakash", "Carpentry Masterclass", "Samudaya Bhavana", "2026-05-11", "05:00 PM"),
            Session("gen_53", "m2", "Sita Devi", "Carpentry Masterclass", "Samudaya Bhavana", "2026-06-06", "09:00 AM"),
            Session("gen_54", "m6", "Kiran Gowda", "Baking Masterclass", "Samudaya Bhavana", "2026-05-23", "01:00 PM"),
            Session("gen_55", "m6", "Kiran Gowda", "Gardening Masterclass", "Samudaya Bhavana", "2026-05-15", "09:00 AM"),
            Session("gen_56", "m2", "Sita Devi", "Classical Dance Masterclass", "Samudaya Bhavana", "2026-06-06", "08:00 AM"),
            Session("gen_57", "m3", "Dr. Prakash", "Woodwork Masterclass", "Samudaya Bhavana", "2026-06-11", "01:00 PM"),
            Session("gen_58", "m6", "Kiran Gowda", "Carpentry Masterclass", "Samudaya Bhavana", "2026-06-03", "11:00 AM"),
            Session("gen_59", "m4", "Ashok Master", "Carpentry Masterclass", "Samudaya Bhavana", "2026-05-13", "01:00 PM"),
            Session("gen_60", "m6", "Kiran Gowda", "History Masterclass", "Samudaya Bhavana", "2026-06-15", "11:00 AM")
            )
        }

        // Load Appreciations
        val appJson = prefs.getString("appreciationsList", null)
        if (appJson != null) {
            val type = object : TypeToken<List<Appreciation>>() {}.type
            _appreciations.value = gson.fromJson(appJson, type)
        } else {
            _appreciations.value = listOf(
                Appreciation("a1", "m3", "Dr. Prakash", "Kiran", "Thank you for explaining gravitation so clearly!")
            )
        }

        // Load Mentors
        val mentorsJson = prefs.getString("mentorsList", null)
        if (mentorsJson != null) {
            val type = object : TypeToken<List<Mentor>>() {}.type
            _mentors.value = gson.fromJson(mentorsJson, type)
        } else {
            _mentors.value = listOf(
                Mentor("m1", "Ramesh Kumar", listOf("Math", "Science"), "Jayanagar", "", 4.8),
                Mentor("m2", "Sita Devi", listOf("Kannada", "History"), "Malleswaram", "", 4.9),
                Mentor("m3", "Dr. Prakash", listOf("Physics", "Math", "Carpentry"), "Indiranagar", "", 5.0),
                Mentor("m4", "Ashok Master", listOf("Carpentry", "Woodwork", "Plumbing"), "J.P. Nagar", "", 4.7),
                Mentor("m5", "Padmavati", listOf("Vocal Music", "Classical Dance", "Baking"), "Basavanagudi", "", 4.9)
            )
        }

        // Fix: Auto-sync any previously registered Gurus that got orphaned from the mentor list
        val currentMentors = _mentors.value.toMutableList()
        var needSync = false
        _userDetails.values.forEach { user ->
            if (user.role == UserRole.GURU && currentMentors.none { it.id == user.id }) {
                currentMentors.add(Mentor(id = user.id, name = user.name, location = user.city, freeHours = "Check calendar for schedule", skills = listOf("General")))
                needSync = true
            }
        }
        if (needSync) {
            _mentors.value = currentMentors
            prefs.edit().putString("mentorsList", gson.toJson(currentMentors)).apply()
        }
    }
    
    fun registerNewUser(user: User, pass: String) {
        _users[user.username] = pass
        _userDetails[user.username] = user
        prefs.edit().putString("usersMap", gson.toJson(_users)).apply()
        prefs.edit().putString("userDetailsMap", gson.toJson(_userDetails)).apply()

        // Fix: Auto-add Guru to Mentor Search List so they show up
        if (user.role == UserRole.GURU) {
            val currentMentors = _mentors.value.toMutableList()
            currentMentors.add(Mentor(id = user.id, name = user.name, location = user.city, freeHours = "Check calendar for schedule"))
            _mentors.value = currentMentors
            prefs.edit().putString("mentorsList", gson.toJson(currentMentors)).apply()
        }
    }

    fun addSession(session: Session) {
        val current = _sessions.value.toMutableList()
        current.add(session.copy(id = "s_${System.currentTimeMillis()}"))
        _sessions.value = current
        prefs.edit().putString("sessionsList", gson.toJson(current)).apply()

        // Fix: Auto-append the new class subject to the Mentor's public profile so the Chips display!
        val allMentors = _mentors.value.toMutableList()
        val index = allMentors.indexOfFirst { it.id == session.mentorId }
        if (index != -1) {
            val mentor = allMentors[index]
            val newSkills = mentor.skills.toMutableSet()
            newSkills.add(session.title)
            
            val newStatus = "Next Class: ${session.date} at ${session.time}"
            allMentors[index] = mentor.copy(skills = newSkills.toList(), freeHours = newStatus)
            
            _mentors.value = allMentors
            prefs.edit().putString("mentorsList", gson.toJson(allMentors)).apply()
        }
    }

    fun getUpcomingSessions(): Flow<List<Session>> = _sessions.map { list ->
        // Fix: Remove strict date filtering to prevent bug if user enters non-'YYYY-MM-DD' dates.
        // It will now just display all scheduled calendar classes!
        list.sortedBy { it.date }
    }

    fun addAppreciation(appreciation: Appreciation) {
        val current = _appreciations.value.toMutableList()
        current.add(appreciation.copy(id = "a${System.currentTimeMillis()}"))
        _appreciations.value = current
        prefs.edit().putString("appreciationsList", gson.toJson(current)).apply()
    }

    fun getMentors(): Flow<List<Mentor>> = _mentors

    fun getAllSkills(): Flow<List<String>> = _mentors.map { list ->
        list.flatMap { it.skills }.distinct().sorted()
    }

    fun getAppreciations(): Flow<List<Appreciation>> = _appreciations
}
