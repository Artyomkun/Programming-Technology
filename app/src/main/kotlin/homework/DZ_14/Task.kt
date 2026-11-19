package homework.DZ_14

data class Task(
    val id: Long,
    val title: String,
    val description: String,
    val isCompleted: Boolean = false
)
