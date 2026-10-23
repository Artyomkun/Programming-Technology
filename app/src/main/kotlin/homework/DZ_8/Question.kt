package homework.DZ_8

data class Question(
    val id: Long,
    val text: String,
    val options: List<String>,
    val correctIndex: Int
)
