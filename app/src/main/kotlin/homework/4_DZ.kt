package homework

/**
 * ДЗ 4: управление книгами в библиотеке.
 *
 * - класс Book: title, author, rating (0..5)
 * - коллекция книг: MutableList<Book>
 * - добавление  -> scope-функция apply
 * - удаление    -> scope-функция let
 * - каталог     -> scope-функция run
 * - средний рейтинг -> scope-функция with
 * - поиск по названию -> filter и find
 */
class Book(
    var title: String = "",
    var author: String = "",
    var rating: Double = 0.0
) {
    override fun toString(): String =
        "\"$title\" — $author, рейтинг: $rating"
}

class Library {
    // Коллекция книг (по требованию задания — MutableList<Book>)
    private val books: MutableList<Book> = mutableListOf()

    /** Добавление книги: начальная настройка полей через scope-функцию apply. */
    fun addBook(title: String, author: String, rating: Double) {
        val book = Book().apply {
            this.title = title.trim()
            this.author = author.trim()
            // рейтинг зажимаем в допустимый диапазон 0..5
            this.rating = rating.coerceIn(0.0, 5.0)
        }
        books.add(book)
        println("Добавлена книга: $book")
    }

    /** Удаление книги по названию: использование scope-функции let. */
    fun removeBook(title: String): Boolean {
        val book = books.find { it.title.equals(title.trim(), ignoreCase = true) }
        return book?.let {
            books.remove(it)
            println("Удалена книга: $it")
            true
        } ?: run {
            println("Книга с названием \"$title\" не найдена")
            false
        }
    }

    /** Поиск книг по названию с помощью filter (находит все совпадения). */
    fun searchWithFilter(query: String): List<Book> =
        books.filter { it.title.contains(query.trim(), ignoreCase = true) }

    /** Поиск первой книги по названию с помощью find. */
    fun findFirst(query: String): Book? =
        books.find { it.title.equals(query.trim(), ignoreCase = true) }

    /** Печать каталога всех книг через scope-функцию run. */
    fun printCatalog(): String = books.run {
        if (isEmpty()) {
            "Библиотека пуста — книг нет."
        } else {
            val header = "Каталог библиотеки (всего книг: $size):"
            val lines = mapIndexed { index, book -> "${index + 1}. $book" }
            (header + "\n" + lines.joinToString("\n"))
        }
    }.also { println(it) }

    /** Средний рейтинг всех книг через scope-функцию with. */
    fun averageRating(): Double = with(books) {
        if (isEmpty()) 0.0 else sumOf { it.rating } / size
    }

    fun averageRatingText(): String =
        if (isEmpty()) {
            "Средний рейтинг: нет книг в библиотеке"
        } else {
            "Средний рейтинг: %.2f (книг: %d)".format(averageRating(), books.size)
        }.also { println(it) }

    fun isEmpty(): Boolean = books.isEmpty()
}

private fun readLineOrExit(prompt: String): String {
    print(prompt)
    return readlnOrNull()?.trim() ?: run {
        println()
        "exit"
    }
}

fun main() {
    val library = Library()

    // Несколько книг для демонстрации работы
    library.addBook("Мастер и Маргарита", "Михаил Булгаков", 4.8)
    library.addBook("Преступление и наказание", "Фёдор Достоевский", 4.9)
    library.addBook("1984", "Джордж Оруэлл", 4.6)

    while (true) {
        println(
            """
            |----- Меню -----
            |1. Добавить книгу
            |2. Удалить книгу
            |3. Найти книгу по названию
            |4. Печать каталога
            |5. Средний рейтинг
            |0. Выход
            """.trimMargin()
        )

        when (readLineOrExit("Выберите действие: ")) {
            "1" -> {
                val title = readLineOrExit("Название: ")
                if (title.isEmpty() || title == "exit") continue
                val author = readLineOrExit("Автор: ")
                if (author.isEmpty() || author == "exit") continue
                val rating = readLineOrExit("Рейтинг (0..5): ")
                    .replace(',', '.')
                    .toDoubleOrNull()
                if (rating == null) {
                    println("Некорректный рейтинг — введите число от 0 до 5")
                } else {
                    library.addBook(title, author, rating)
                }
            }
            "2" -> {
                val title = readLineOrExit("Название удаляемой книги: ")
                if (title.isNotEmpty() && title != "exit") library.removeBook(title)
            }
            "3" -> {
                val query = readLineOrExit("Что ищем (название): ")
                if (query.isEmpty() || query == "exit") continue

                val all = library.searchWithFilter(query)
                if (all.isEmpty()) {
                    println("Ничего не найдено по запросу \"$query\"")
                } else {
                    println("Найдено книг (filter): ${all.size}")
                    all.forEach { println("  - $it") }
                }

                library.findFirst(query)?.let {
                    println("Первая найденная книга (find): $it")
                }
            }
            "4" -> library.printCatalog()
            "5" -> library.averageRatingText()
            "0", "exit" -> {
                println("Выход из программы")
                return
            }
            else -> println("Неизвестная команда, попробуйте ещё раз")
        }
        println()
    }
}
