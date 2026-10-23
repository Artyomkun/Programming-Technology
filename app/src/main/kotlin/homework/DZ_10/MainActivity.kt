package homework.DZ_10

import android.database.sqlite.SQLiteException
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.RadioGroup
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import homework.R
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {
    private lateinit var reader: Reader
    private lateinit var administrator: Administrator
    private lateinit var titleInput: EditText
    private lateinit var authorInput: EditText
    private lateinit var statusText: TextView
    private lateinit var catalogText: TextView
    private lateinit var addBookButton: Button
    private lateinit var borrowBookButton: Button
    private lateinit var returnBookButton: Button
    private lateinit var readerActions: View

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_dz10)

        titleInput = findViewById(R.id.book_title)
        authorInput = findViewById(R.id.book_author)
        statusText = findViewById(R.id.status_text)
        catalogText = findViewById(R.id.catalog_text)
        addBookButton = findViewById(R.id.add_book_button)
        borrowBookButton = findViewById(R.id.borrow_book_button)
        returnBookButton = findViewById(R.id.return_book_button)
        readerActions = findViewById(R.id.reader_actions)

        findViewById<RadioGroup>(R.id.role_group).setOnCheckedChangeListener { _, checkedId ->
            updateRole(checkedId)
        }
        updateRole(findViewById<RadioGroup>(R.id.role_group).checkedRadioButtonId)
        setActionsEnabled(false)

        addBookButton.setOnClickListener {
            runDatabaseAction {
                val added = administrator.addBook(
                    titleInput.text.toString(),
                    authorInput.text.toString()
                )
                statusText.setText(
                    if (added) R.string.dz10_added else R.string.dz10_add_failed
                )
                if (added) {
                    titleInput.text.clear()
                    authorInput.text.clear()
                    refreshCatalog()
                }
            }
        }

        borrowBookButton.setOnClickListener {
            runDatabaseAction {
                val borrowed = reader.borrowBook(titleInput.text.toString())
                statusText.setText(
                    if (borrowed) R.string.dz10_borrowed else R.string.dz10_borrow_failed
                )
                if (borrowed) {
                    titleInput.text.clear()
                    refreshCatalog()
                }
            }
        }

        returnBookButton.setOnClickListener {
            runDatabaseAction {
                val returned = reader.returnBook(titleInput.text.toString())
                statusText.setText(
                    if (returned) R.string.dz10_returned else R.string.dz10_return_failed
                )
                if (returned) {
                    titleInput.text.clear()
                    refreshCatalog()
                }
            }
        }

        val database = LibraryDatabase.getInstance(applicationContext)
        lifecycleScope.launch {
            try {
                val administratorDao = database.administratorDao()
                administratorDao.insertAdministrator(
                    AdministratorEntity(name = getString(R.string.dz10_administrator))
                )
                val savedAdministrator = administratorDao.getAdministrator()
                if (savedAdministrator == null) {
                    statusText.setText(R.string.dz10_database_error)
                    return@launch
                }

                val bookDao = database.bookDao()
                administrator = Administrator(savedAdministrator.name, bookDao)
                reader = Reader("default-reader", bookDao)
                refreshCatalog()
                setActionsEnabled(true)
            } catch (_: SQLiteException) {
                statusText.setText(R.string.dz10_database_error)
            }
        }
    }

    private fun runDatabaseAction(action: suspend () -> Unit) {
        lifecycleScope.launch {
            try {
                action()
            } catch (_: SQLiteException) {
                statusText.setText(R.string.dz10_database_error)
            }
        }
    }

    private suspend fun refreshCatalog() {
        val books = administrator.books()
        catalogText.text = if (books.isEmpty()) {
            getString(R.string.dz10_empty_catalog)
        } else {
            books.joinToString(separator = "\n") { book ->
                getString(
                    R.string.dz10_catalog_item,
                    book.title,
                    book.author,
                    getString(
                        if (book.isAvailable) R.string.dz10_available
                        else R.string.dz10_unavailable
                    )
                )
            }
        }
    }

    private fun setActionsEnabled(enabled: Boolean) {
        addBookButton.isEnabled = enabled
        borrowBookButton.isEnabled = enabled
        returnBookButton.isEnabled = enabled
    }

    private fun updateRole(checkedId: Int) {
        val isAdministrator = checkedId == R.id.role_administrator
        addBookButton.visibility = if (isAdministrator) View.VISIBLE else View.GONE
        authorInput.visibility = if (isAdministrator) View.VISIBLE else View.GONE
        readerActions.visibility = if (isAdministrator) View.GONE else View.VISIBLE
        statusText.text = ""
    }
}
