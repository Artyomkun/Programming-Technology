package homework.DZ_10

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "administrators")
data class AdministratorEntity(
    @PrimaryKey val id: Int = DEFAULT_ID,
    val name: String
) {
    companion object {
        const val DEFAULT_ID = 1
    }
}
