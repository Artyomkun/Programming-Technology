package homework.DZ_11

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import homework.R

class MainActivity : AppCompatActivity() {
    private var currentQuestionIndex = 0
    private var selectedOptions = IntArray(QuizQuestions.all.size) { NO_ANSWER }

    val score: Int
        get() = selectedOptions.indices.sumOf { questionIndex ->
            val optionIndex = selectedOptions[questionIndex]
            if (optionIndex == NO_ANSWER) 0
            else QuizQuestions.all[questionIndex].options[optionIndex].points
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_dz11)

        if (savedInstanceState == null) {
            showFragment(StartFragment())
        } else {
            currentQuestionIndex = savedInstanceState.getInt(KEY_QUESTION_INDEX, 0)
            val savedOptions = savedInstanceState.getIntArray(KEY_SELECTED_OPTIONS)
            if (savedOptions?.size == QuizQuestions.all.size) {
                selectedOptions = savedOptions
            }
        }
    }

    override fun onSaveInstanceState(outState: Bundle) {
        outState.putInt(KEY_QUESTION_INDEX, currentQuestionIndex)
        outState.putIntArray(KEY_SELECTED_OPTIONS, selectedOptions)
        super.onSaveInstanceState(outState)
    }

    fun startQuiz() {
        currentQuestionIndex = 0
        selectedOptions = IntArray(QuizQuestions.all.size) { NO_ANSWER }
        showFragment(QuizFragment())
    }

    fun selectOption(optionIndex: Int) {
        selectedOptions[currentQuestionIndex] = optionIndex
    }

    fun previousQuestion() {
        if (currentQuestionIndex > 0) {
            currentQuestionIndex--
            showFragment(QuizFragment())
        } else {
            showFragment(StartFragment())
        }
    }

    fun nextQuestion() {
        if (selectedOptions[currentQuestionIndex] == NO_ANSWER) return

        if (currentQuestionIndex == QuizQuestions.all.lastIndex) {
            showFragment(ResultFragment())
        } else {
            currentQuestionIndex++
            showFragment(QuizFragment())
        }
    }

    fun restartQuiz() {
        startQuiz()
    }

    fun currentQuestion(): QuizQuestion = QuizQuestions.all[currentQuestionIndex]

    fun currentQuestionNumber(): Int = currentQuestionIndex

    fun selectedOptionIndex(): Int = selectedOptions[currentQuestionIndex]

    fun resultTitle(): String = when {
        score <= 3 -> getString(R.string.dz11_result_beginner_title)
        score <= 7 -> getString(R.string.dz11_result_practitioner_title)
        else -> getString(R.string.dz11_result_expert_title)
    }

    fun resultDescription(): String = when {
        score <= 3 -> getString(R.string.dz11_result_beginner_description)
        score <= 7 -> getString(R.string.dz11_result_practitioner_description)
        else -> getString(R.string.dz11_result_expert_description)
    }

    fun answerSummary(): String = QuizQuestions.all.mapIndexed { index, question ->
        val selected = selectedOptions[index]
        getString(
            R.string.dz11_answer_summary_item,
            index + 1,
            question.options[selected].text
        )
    }.joinToString(separator = "\n")

    private fun showFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.dz11_fragment_container, fragment)
            .commit()
    }

    companion object {
        private const val NO_ANSWER = -1
        private const val KEY_QUESTION_INDEX = "question_index"
        private const val KEY_SELECTED_OPTIONS = "selected_options"
    }
}
