package homework.DZ_11

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.TextView
import androidx.fragment.app.Fragment
import homework.R

class QuizFragment : Fragment() {
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View = inflater.inflate(R.layout.fragment_dz11_quiz, container, false)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val activity = requireActivity() as MainActivity
        val questionIndex = activity.currentQuestionNumber()
        val question = activity.currentQuestion()
        val answerGroup = view.findViewById<RadioGroup>(R.id.dz11_answer_group)
        val answerButtons = listOf(
            view.findViewById<RadioButton>(R.id.dz11_answer_1),
            view.findViewById<RadioButton>(R.id.dz11_answer_2),
            view.findViewById<RadioButton>(R.id.dz11_answer_3)
        )
        val nextButton = view.findViewById<Button>(R.id.dz11_next_button)

        view.findViewById<TextView>(R.id.dz11_progress).text =
            getString(R.string.dz11_progress, questionIndex + 1, QuizQuestions.all.size)
        view.findViewById<TextView>(R.id.dz11_question).text = question.text
        question.options.forEachIndexed { index, option ->
            answerButtons[index].text = option.text
            answerButtons[index].isChecked = index == activity.selectedOptionIndex()
        }
        nextButton.isEnabled = activity.selectedOptionIndex() >= 0

        answerGroup.setOnCheckedChangeListener { _, checkedId ->
            val index = answerButtons.indexOfFirst { it.id == checkedId }
            if (index >= 0) {
                activity.selectOption(index)
                nextButton.isEnabled = true
            }
        }

        view.findViewById<Button>(R.id.dz11_previous_button).setOnClickListener {
            activity.previousQuestion()
        }
        nextButton.setOnClickListener {
            activity.nextQuestion()
        }
    }
}
