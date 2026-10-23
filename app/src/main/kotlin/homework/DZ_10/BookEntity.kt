package homework.DZ_10

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "books")
data class BookEntity(
    @PrimaryKey val bookKey: String,
    val title: String,
    val author: String,
    val borrowedBy: String? = null
)
