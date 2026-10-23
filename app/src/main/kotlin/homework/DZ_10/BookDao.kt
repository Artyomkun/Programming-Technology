package homework.DZ_10

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

@Dao
interface BookDao {
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun addBook(book: BookEntity): Long

    @Query("SELECT * FROM books ORDER BY title COLLATE NOCASE")
    suspend fun getAllBooks(): List<BookEntity>

    @Query("UPDATE books SET borrowedBy = :readerId WHERE bookKey = :bookKey AND borrowedBy IS NULL")
    suspend fun borrowBook(bookKey: String, readerId: String): Int

    @Query("UPDATE books SET borrowedBy = NULL WHERE bookKey = :bookKey AND borrowedBy = :readerId")
    suspend fun returnBook(bookKey: String, readerId: String): Int

    @Query("SELECT * FROM books WHERE borrowedBy = :readerId ORDER BY title COLLATE NOCASE")
    suspend fun getBorrowedBooks(readerId: String): List<BookEntity>
}
