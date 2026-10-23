package homework.DZ_10

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

@Dao
interface AdministratorDao {
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertAdministrator(administrator: AdministratorEntity): Long

    @Query("SELECT * FROM administrators WHERE id = :id LIMIT 1")
    suspend fun getAdministrator(id: Int = AdministratorEntity.DEFAULT_ID): AdministratorEntity?
}
