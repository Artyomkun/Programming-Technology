package homework.DZ_8

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import homework.databinding.FragmentQuizBinding

class QuizFragment : Fragment() {

    private var _binding: FragmentQuizBinding? = null
    private val binding get() = _binding!!

    private val dbHelper by lazy { QuestionDbHelper(requireContext()) }
    private val questions by lazy { dbHelper.getQuestions().take(5) }
    private var currentIndex = 0
    private var correctAnswers = 0

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentQuizBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        renderQuestion()
    }

    private fun renderQuestion() {
        if (currentIndex >= questions.size) {
            finishQuiz()
            return
        }

        val question = questions[currentIndex]
        val options = question.options

        binding.tvQuestion.text = "${currentIndex + 1}. ${question.text}"
        binding.tvProgress.text = "Вопрос ${currentIndex + 1} из ${questions.size}"

        val buttons = listOf(binding.btnOption1, binding.btnOption2, binding.btnOption3, binding.btnOption4)

        buttons.forEachIndexed { index, button ->
            button.text = options[index]
            button.setOnClickListener {
                if (index == question.correctIndex) {
                    correctAnswers++
                }
                currentIndex++
                renderQuestion()
            }
        }
    }

    private fun finishQuiz() {
        val login = requireActivity().getSharedPreferences("dz8_prefs", 0)
            .getString("login", "Гость") ?: "Гость"
        (requireActivity() as MainActivity).openResultScreen(login, correctAnswers, questions.size)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        dbHelper.close()
        _binding = null
    }
}
