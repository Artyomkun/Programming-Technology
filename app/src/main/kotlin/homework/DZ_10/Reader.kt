package homework.DZ_10

import java.util.Locale

class Reader(
    val name: String,
    bookDao: BookDao
) : BookBorrowing by ReaderBorrowingService(name, bookDao)

private class ReaderBorrowingService(
    private val readerId: String,
    private val bookDao: BookDao
) : BookBorrowing {
    override suspend fun borrowBook(title: String): Boolean {
        val key = title.trim().lowercase(Locale.ROOT)
        if (key.isEmpty()) return false
        return bookDao.borrowBook(key, readerId) > 0
    }

    override suspend fun returnBook(title: String): Boolean {
        val key = title.trim().lowercase(Locale.ROOT)
        if (key.isEmpty()) return false
        return bookDao.returnBook(key, readerId) > 0
    }

    override suspend fun borrowedBooks(): List<Book> =
        bookDao.getBorrowedBooks(readerId).map { entity ->
            Book(entity.title, entity.author, isAvailable = false)
        }
}
