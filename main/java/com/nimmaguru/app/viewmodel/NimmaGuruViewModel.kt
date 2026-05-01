package com.nimmaguru.app.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.nimmaguru.app.data.model.Appreciation
import com.nimmaguru.app.data.model.Mentor
import com.nimmaguru.app.data.model.Session
import com.nimmaguru.app.data.model.UserRole
import com.nimmaguru.app.data.model.User
import com.nimmaguru.app.data.repository.MentorRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class NimmaGuruViewModel(application: Application) : AndroidViewModel(application) {
    private val repository = MentorRepository(application)

    val userRole = MutableStateFlow<UserRole?>(null)
    val currentUser = MutableStateFlow<User?>(null)

    val searchQuery = MutableStateFlow("")
    val selectedSkills = MutableStateFlow<Set<String>>(emptySet())

    val allSkills: StateFlow<List<String>> = repository.getAllSkills()
        .stateIn(viewModelScope, SharingStarted.Lazily, emptyList())

    val mentors: StateFlow<List<Mentor>> = combine(
        repository.getMentors(),
        searchQuery,
        selectedSkills
    ) { mentorList, query, skills ->
        mentorList.filter { mentor ->
            val matchQuery = query.isEmpty() || mentor.name.contains(query, true) || mentor.skills.any { it.contains(query, true) }
            val matchSkills = skills.isEmpty() || mentor.skills.any { it in skills }
            matchQuery && matchSkills
        }
    }.stateIn(viewModelScope, SharingStarted.Lazily, emptyList())

    val upcomingSessions: StateFlow<List<Session>> = repository.getUpcomingSessions()
        .stateIn(viewModelScope, SharingStarted.Lazily, emptyList())

    val appreciations: StateFlow<List<Appreciation>> = repository.getAppreciations()
        .stateIn(viewModelScope, SharingStarted.Lazily, emptyList())

    fun updateSearchQuery(query: String) {
        searchQuery.value = query
    }

    fun toggleSkillFilter(skill: String) {
        val current = selectedSkills.value.toMutableSet()
        if (current.contains(skill)) current.remove(skill) else current.add(skill)
        selectedSkills.value = current
    }

    fun saveGuruSession(subject: String, date: String, time: String) {
        val cUser = currentUser.value ?: return
        repository.addSession(
            Session(
                mentorId = cUser.id,
                mentorName = cUser.name,
                title = subject,
                date = date,
                time = time
            )
        )
    }
    
    fun sendThankYou(mentorName: String, studentName: String, note: String) {
        repository.addAppreciation(Appreciation(mentorName = mentorName, studentName = studentName, note = note))
    }

    fun login(user: String, pass: String): Boolean {
        if (repository._users[user] == pass) {
            val uData = repository._userDetails[user]
            if (uData != null) {
                userRole.value = uData.role
                currentUser.value = uData
                return true
            }
        }
        return false
    }

    fun register(user: User, pass: String) {
        repository.registerNewUser(user, pass)
    }

    fun logout() {
        userRole.value = null
        currentUser.value = null
    }
}
