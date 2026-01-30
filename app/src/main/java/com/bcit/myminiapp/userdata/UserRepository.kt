package com.bcit.myminiapp.userdata

import com.bcit.myminiapp.colorapidata.ColorScheme
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

/**
 * Data Access Logic. (DAL) Notice how it takes in a DAO and uses
 * the DAO to access the database. (Another layer of abstraction)
 * Layer of abstraction between data sources and business logic
 */

class UserRepository(private val userDao: UserDao) {

    fun insertEntity(user: LocalUser) {
            userDao.add(user)
    }

    fun getAll(): List<LocalUser> {
        return userDao.getAll()
    }

    fun findUserById(userId: Int): LocalUser? {
        return userDao.getUserById(userId)
    }

    fun findUserByEmail(email: String): LocalUser? {
        return userDao.findUserByEmail(email)
    }

    fun addToFavSchemes(currentScheme: ColorScheme, uid: Int) {
        userDao.addFavoriteScheme(uid, currentScheme)
    }
}