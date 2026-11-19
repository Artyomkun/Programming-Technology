package homework.DZ_14

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.LinearLayout
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.ItemTouchHelper
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.google.android.material.snackbar.Snackbar
import com.google.android.material.textfield.TextInputEditText
import com.google.android.material.textfield.TextInputLayout
import homework.R
import homework.databinding.FragmentDz14TaskListBinding
import org.json.JSONArray
import org.json.JSONObject

class TaskListFragment : Fragment() {

    private var _binding: FragmentDz14TaskListBinding? = null
    private val binding get() = _binding!!
    private val tasks = mutableListOf<Task>()
    private lateinit var taskAdapter: TaskAdapter
    private var filter = TaskFilter.ALL
    private var searchQuery = ""

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentDz14TaskListBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        loadTasks()
        setupRecyclerView()
        setupFilters()
        setupSearch()
        setupAddButton()
        refreshList()
    }

    private fun setupRecyclerView() {
        taskAdapter = TaskAdapter(
            onCompletionChanged = ::setTaskCompletion,
            onTaskClick = ::showTaskDialog
        )
        binding.recyclerView.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = taskAdapter
        }

        val swipeToDelete = object : ItemTouchHelper.SimpleCallback(
            0,
            ItemTouchHelper.LEFT or ItemTouchHelper.RIGHT
        ) {
            override fun onMove(
                recyclerView: RecyclerView,
                viewHolder: RecyclerView.ViewHolder,
                target: RecyclerView.ViewHolder
            ): Boolean = false

            override fun onSwiped(viewHolder: RecyclerView.ViewHolder, direction: Int) {
                val adapterPosition = viewHolder.bindingAdapterPosition
                if (adapterPosition == RecyclerView.NO_POSITION) return
                val task = taskAdapter.currentList[adapterPosition]
                val originalPosition = tasks.indexOfFirst { it.id == task.id }
                if (originalPosition < 0) {
                    refreshList()
                    return
                }

                tasks.removeAt(originalPosition)
                saveTasks()
                refreshList()
                Snackbar.make(binding.root, R.string.dz14_task_deleted, Snackbar.LENGTH_LONG)
                    .setAction(R.string.dz14_undo) {
                        tasks.add(originalPosition.coerceAtMost(tasks.size), task)
                        saveTasks()
                        refreshList()
                    }
                    .show()
            }
        }
        ItemTouchHelper(swipeToDelete).attachToRecyclerView(binding.recyclerView)
    }

    private fun setupFilters() {
        binding.chipGroup.setOnCheckedStateChangeListener { _, checkedIds ->
            filter = when (checkedIds.firstOrNull()) {
                R.id.chip_active -> TaskFilter.ACTIVE
                R.id.chip_completed -> TaskFilter.COMPLETED
                else -> TaskFilter.ALL
            }
            refreshList()
        }
    }

    private fun setupSearch() {
        binding.etSearch.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(text: CharSequence?, start: Int, count: Int, after: Int) = Unit

            override fun onTextChanged(text: CharSequence?, start: Int, before: Int, count: Int) {
                searchQuery = text?.toString()?.trim().orEmpty()
                refreshList()
            }

            override fun afterTextChanged(text: Editable?) = Unit
        })
    }

    private fun setupAddButton() {
        binding.fabAdd.setOnClickListener { showTaskDialog() }
    }

    private fun refreshList() {
        val query = searchQuery.trim()
        val visibleTasks = tasks.filter { task ->
            val matchesFilter = when (filter) {
                TaskFilter.ALL -> true
                TaskFilter.ACTIVE -> !task.isCompleted
                TaskFilter.COMPLETED -> task.isCompleted
            }
            matchesFilter && (
                query.isEmpty() ||
                    task.title.contains(query, ignoreCase = true) ||
                    task.description.contains(query, ignoreCase = true)
                )
        }
        taskAdapter.submitList(visibleTasks)
        binding.tvEmpty.visibility = if (visibleTasks.isEmpty()) View.VISIBLE else View.GONE
        binding.recyclerView.visibility = if (visibleTasks.isEmpty()) View.GONE else View.VISIBLE
    }

    private fun setTaskCompletion(task: Task, isCompleted: Boolean) {
        val index = tasks.indexOfFirst { it.id == task.id }
        if (index == -1) return
        tasks[index] = tasks[index].copy(isCompleted = isCompleted)
        saveTasks()
        refreshList()
    }

    private fun showTaskDialog(task: Task? = null) {
        val context = requireContext()
        val form = LinearLayout(context).apply {
            orientation = LinearLayout.VERTICAL
            val horizontalPadding = (24 * resources.displayMetrics.density).toInt()
            setPadding(horizontalPadding, 0, horizontalPadding, 0)
        }
        val titleLayout = TextInputLayout(context).apply {
            hint = getString(R.string.dz14_task_title_hint)
        }
        val titleInput = TextInputEditText(titleLayout.context).apply {
            setText(task?.title.orEmpty())
            setSingleLine(true)
        }
        titleLayout.addView(titleInput)

        val descriptionLayout = TextInputLayout(context).apply {
            hint = getString(R.string.dz14_task_description_hint)
        }
        val descriptionInput = TextInputEditText(descriptionLayout.context).apply {
            setText(task?.description.orEmpty())
            minLines = 2
            maxLines = 4
        }
        descriptionLayout.addView(descriptionInput)

        form.addView(titleLayout)
        form.addView(descriptionLayout)

        val dialog = MaterialAlertDialogBuilder(context)
            .setTitle(if (task == null) R.string.dz14_add_task else R.string.dz14_edit_task)
            .setView(form)
            .setNegativeButton(R.string.dz14_cancel, null)
            .setPositiveButton(if (task == null) R.string.dz14_add else R.string.dz14_save, null)
            .create()

        dialog.setOnShowListener {
            dialog.getButton(android.app.AlertDialog.BUTTON_POSITIVE).setOnClickListener {
                val title = titleInput.text?.toString()?.trim().orEmpty()
                if (title.isBlank()) {
                    titleLayout.error = getString(R.string.dz14_title_required)
                    return@setOnClickListener
                }
                titleLayout.error = null
                val description = descriptionInput.text?.toString()?.trim().orEmpty()
                if (task == null) {
                    tasks.add(
                        Task(
                            id = System.nanoTime(),
                            title = title,
                            description = description
                        )
                    )
                } else {
                    val index = tasks.indexOfFirst { it.id == task.id }
                    if (index != -1) {
                        tasks[index] = task.copy(title = title, description = description)
                    }
                }
                saveTasks()
                refreshList()
                dialog.dismiss()
            }
        }
        dialog.show()
    }

    private fun loadTasks() {
        val preferences = requireContext().getSharedPreferences(PREFERENCES_NAME, 0)
        if (!preferences.contains(TASKS_KEY)) {
            tasks.addAll(
                listOf(
                    Task(1L, "Подготовить RecyclerView", "Настроить адаптер и ViewHolder"),
                    Task(2L, "Добавить поиск по задачам", "Проверить фильтрацию по названию и описанию"),
                    Task(3L, "Сделать экран адаптивным", "Проверить интерфейс на эмуляторе", true),
                    Task(4L, "Сохранить список", "Данные должны оставаться после перезапуска")
                )
            )
            saveTasks()
            return
        }

        val savedTasks = JSONArray(preferences.getString(TASKS_KEY, "[]"))
        for (index in 0 until savedTasks.length()) {
            val item = savedTasks.getJSONObject(index)
            tasks.add(
                Task(
                    id = item.getLong("id"),
                    title = item.getString("title"),
                    description = item.optString("description"),
                    isCompleted = item.optBoolean("isCompleted")
                )
            )
        }
    }

    private fun saveTasks() {
        val savedTasks = JSONArray()
        tasks.forEach { task ->
            savedTasks.put(
                JSONObject()
                    .put("id", task.id)
                    .put("title", task.title)
                    .put("description", task.description)
                    .put("isCompleted", task.isCompleted)
            )
        }
        requireContext().getSharedPreferences(PREFERENCES_NAME, 0)
            .edit()
            .putString(TASKS_KEY, savedTasks.toString())
            .apply()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    private enum class TaskFilter {
        ALL,
        ACTIVE,
        COMPLETED
    }

    private companion object {
        const val PREFERENCES_NAME = "dz14_tasks"
        const val TASKS_KEY = "items"
    }
}
