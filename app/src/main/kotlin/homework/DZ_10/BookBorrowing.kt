package homework.DZ_10

interface BookBorrowing {
    suspend fun borrowBook(title: String): Boolean
    suspend fun returnBook(title: String): Boolean
    suspend fun borrowedBooks(): List<Book>
}
