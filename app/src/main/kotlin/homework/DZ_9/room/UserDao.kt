package homework.DZ_9.room

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface UserDao {

    @Insert
    suspend fun insert(user: User)

    @Query("SELECT * FROM users ORDER BY createdAt DESC")
    suspend fun getAll(): List<User>

    @Query("DELETE FROM users")
    suspend fun deleteAll()
}