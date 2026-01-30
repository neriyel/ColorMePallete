package com.bcit.myminiapp.userdata

import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.toMutableStateList
import com.bcit.myminiapp.colorapidata.ColorScheme
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch


/**
 * business logic stateholder
 */
class UsersState(
    private val repository: UserRepository,
    private val coroutineScope: CoroutineScope
    ) {

    // Favorited color schemes
    val favoriteSchemes = mutableStateOf<List<ColorScheme>>(emptyList())

    private var users = repository.getAll().toMutableStateList()

    fun add(localUser: LocalUser) {
        repository.insertEntity(localUser)
    }

    fun refresh() {
        users.apply {
            clear()
            addAll(repository.getAll())
        }
    }
    fun addToFavSchemes(currentScheme: ColorScheme, uid: Int) {
        coroutineScope.launch {
            repository.addToFavSchemes(currentScheme, uid)
            refreshFavoritesForUser(uid)
        }
    }
    // Function to refresh favorites for a specific user
    fun refreshFavoritesForUser(userId: Int?) {
        if (userId != null) {
            coroutineScope.launch {
                val user = repository.findUserById(userId)
                favoriteSchemes.value = user?.favSchemes ?: emptyList()
            }
        } else {
            favoriteSchemes.value = emptyList()
        }
    }

    fun findUserById(currentUserId: Int): LocalUser? {
        return repository.findUserById(currentUserId)
    }

    fun findUserByEmail(email: String): LocalUser? {
        return repository.findUserByEmail(email)
    }



}