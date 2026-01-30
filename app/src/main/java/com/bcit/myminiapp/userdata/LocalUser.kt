package com.bcit.myminiapp.userdata

import android.content.Context
import androidx.room.ColumnInfo
import androidx.room.Dao
import androidx.room.Database
import androidx.room.Entity
import androidx.room.Insert
import androidx.room.PrimaryKey
import androidx.room.Query
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.Transaction
import androidx.room.TypeConverter
import androidx.room.TypeConverters
import androidx.room.Update
import com.bcit.myminiapp.colorapidata.ColorScheme
import com.google.gson.Gson

@Entity(tableName = "user_table")
data class LocalUser(
    @PrimaryKey(autoGenerate = true) val uid: Int? = null,
    @ColumnInfo(name = "user_name") val userName: String?,
    val email: String?,
    @ColumnInfo(name = "fav_schemes") val favSchemes: List<ColorScheme>?
    )

@Dao
interface UserDao{

    @Insert
    fun add(user: LocalUser)

    @Query("SELECT * FROM user_table")
    fun getAll(): List<LocalUser>

    @Update
    fun update(user: LocalUser)

    @Query("SELECT * FROM user_table WHERE uid = :userId")
    fun getUserById(userId: Int): LocalUser?

    @Query("SELECT * FROM user_table WHERE email = :email LIMIT 1")
    fun findUserByEmail(email: String): LocalUser?

    @Transaction
    fun addFavoriteScheme(userId: Int, scheme: ColorScheme) {
        val user = getUserById(userId)
        if (user != null) {
            val updatedFavs = (user.favSchemes ?: emptyList()) + scheme
            val updatedUser = user.copy(favSchemes = updatedFavs)
            update(updatedUser)
        }
    }

}

@Database(entities = [LocalUser::class], version = 2)
@TypeConverters(Converters::class) // Since Kotlin doesnt store custom objects in Rooms
abstract class AppDatabase : RoomDatabase() {
    abstract fun userDao(): UserDao
}

object MyDatabase {
    fun getDatabase(context: Context) : AppDatabase {
        return Room.databaseBuilder(
            context,
            AppDatabase::class.java, "my_db" // Klass: prevents small freezes?
        )
            .fallbackToDestructiveMigration()
            .allowMainThreadQueries()
            .build()
    }
}

/**
 * This was all GPT
 */
class Converters {
    @TypeConverter
    fun fromColorSchemeList(value: List<ColorScheme>?): String? {
        return Gson().toJson(value)
    }

    @TypeConverter
    fun toColorSchemeList(value: String?): List<ColorScheme>? {
        val listType = object : com.google.gson.reflect.TypeToken<List<ColorScheme>>() {}.type
        return Gson().fromJson(value, listType)
    }
}