package homework.DZ_8

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class QuestionDbHelper(context: Context) : SQLiteOpenHelper(context, DB_NAME, null, DB_VERSION) {

    companion object {
        private const val DB_NAME = "dz8_quiz.db"
        private const val DB_VERSION = 1
    }

    override fun onCreate(db: SQLiteDatabase) {
        db.execSQL(
            "CREATE TABLE questions (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "question_text TEXT NOT NULL, " +
                "option_a TEXT NOT NULL, " +
                "option_b TEXT NOT NULL, " +
                "option_c TEXT NOT NULL, " +
                "option_d TEXT NOT NULL, " +
                "correct_option INTEGER NOT NULL)"
        )

        val questions = listOf(
            arrayOf(
                "Какой язык используется для разработки Android-приложений на платформе Kotlin?",
                "Java",
                "Kotlin",
                "C#",
                "Swift",
                "1"
            ),
            arrayOf(
                "Что из перечисленного является компонентом Android UI?",
                "Activity",
                "StringBuilder",
                "HashMap",
                "ThreadPoolExecutor",
                "0"
            ),
            arrayOf(
                "Где обычно хранятся данные пользователя в Android для простых настроек?",
                "SharedPreferences",
                "Socket",
                "IntentService",
                "Retrofit",
                "0"
            ),
            arrayOf(
                "Какой класс помогает работать с SQLite в Android?",
                "SQLiteOpenHelper",
                "BroadcastReceiver",
                "ViewModel",
                "ContentResolver",
                "0"
            ),
            arrayOf(
                "Что делает Fragment в Android?",
                "Представляет часть UI внутри Activity",
                "Создает сеть",
                "Печатает лог",
                "Компилирует код",
                "0"
            ),
            arrayOf(
                "Какой метод вызывается после создания Activity?",
                "onCreate()",
                "start()",
                "resume()",
                "attach()",
                "0"
            )
        )

        questions.forEach { item ->
            val values = ContentValues().apply {
                put("question_text", item[0])
                put("option_a", item[1])
                put("option_b", item[2])
                put("option_c", item[3])
                put("option_d", item[4])
                put("correct_option", item[5].toInt())
            }
            db.insert("questions", null, values)
        }
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS questions")
        onCreate(db)
    }

    fun getQuestions(): List<Question> {
        val questions = mutableListOf<Question>()
        val cursor = readableDatabase.query(
            "questions",
            null,
            null,
            null,
            null,
            null,
            "id ASC"
        )

        while (cursor.moveToNext()) {
            val id = cursor.getLong(cursor.getColumnIndexOrThrow("id"))
            val text = cursor.getString(cursor.getColumnIndexOrThrow("question_text"))
            val options = listOf(
                cursor.getString(cursor.getColumnIndexOrThrow("option_a")),
                cursor.getString(cursor.getColumnIndexOrThrow("option_b")),
                cursor.getString(cursor.getColumnIndexOrThrow("option_c")),
                cursor.getString(cursor.getColumnIndexOrThrow("option_d"))
            )
            val correctIndex = cursor.getInt(cursor.getColumnIndexOrThrow("correct_option"))
            questions.add(Question(id, text, options, correctIndex))
        }
        cursor.close()
        return questions
    }
}
