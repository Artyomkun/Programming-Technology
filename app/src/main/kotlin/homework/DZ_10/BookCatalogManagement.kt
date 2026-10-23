package homework.DZ_10

interface BookCatalogManagement {
    suspend fun addBook(title: String, author: String): Boolean
    suspend fun books(): List<Book>
}
