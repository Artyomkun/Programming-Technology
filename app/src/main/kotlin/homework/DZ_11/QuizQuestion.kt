package homework.DZ_11

data class QuizOption(
    val text: String,
    val points: Int
)

data class QuizQuestion(
    val text: String,
    val options: List<QuizOption>
)

object QuizQuestions {
    val all = listOf(
        QuizQuestion(
            "Когда появляется новая задача, вы сначала…",
            listOf(
                QuizOption("Сразу пробую несколько решений", 2),
                QuizOption("Составляю план действий", 1),
                QuizOption("Жду подробных инструкций", 0)
            )
        ),
        QuizQuestion(
            "Если код не работает, вы…",
            listOf(
                QuizOption("Проверяю ошибки и экспериментирую", 2),
                QuizOption("Ищу похожий пример и адаптирую его", 1),
                QuizOption("Откладываю задачу", 0)
            )
        ),
        QuizQuestion(
            "Как вы относитесь к командной работе?",
            listOf(
                QuizOption("Люблю обсуждать идеи и помогать команде", 2),
                QuizOption("Работаю в команде, когда это нужно", 1),
                QuizOption("Предпочитаю всё делать один", 0)
            )
        ),
        QuizQuestion(
            "Что важнее всего в готовом приложении?",
            listOf(
                QuizOption("Надёжность и понятность для пользователя", 2),
                QuizOption("Чтобы задача была выполнена", 1),
                QuizOption("Чтобы было как можно больше функций", 0)
            )
        ),
        QuizQuestion(
            "Как вы учитесь новому?",
            listOf(
                QuizOption("Пробую на практике и делаю свой проект", 2),
                QuizOption("Читаю материалы и повторяю примеры", 1),
                QuizOption("Изучаю новое только при необходимости", 0)
            )
        )
    )
}
