package homework.DZ_10

import java.util.Locale

class Administrator(
    val name: String,
    bookDao: BookDao
) : BookCatalogManagement by CatalogManagementService(bookDao)

private class CatalogManagementService(
    private val bookDao: BookDao
) : BookCatalogManagement {
    override suspend fun addBook(title: String, author: String): Boolean {
        val normalizedTitle = title.trim()
        val normalizedAuthor = author.trim()
        if (normalizedTitle.isEmpty() || normalizedAuthor.isEmpty()) return false

        val key = normalizedTitle.lowercase(Locale.ROOT)
        val result = bookDao.addBook(
            BookEntity(
                bookKey = key,
                title = normalizedTitle,
                author = normalizedAuthor
            )
        )
        return result != -1L
    }

    override suspend fun books(): List<Book> =
        bookDao.getAllBooks().map { entity ->
            Book(
                title = entity.title,
                author = entity.author,
                isAvailable = entity.borrowedBy == null
            )
        }
}
