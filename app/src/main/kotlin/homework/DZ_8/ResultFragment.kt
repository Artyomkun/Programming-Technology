package homework.DZ_8

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import homework.databinding.FragmentResultBinding

class ResultFragment : Fragment() {

    private var _binding: FragmentResultBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentResultBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val login = arguments?.getString(ARG_LOGIN) ?: "Гость"
        val correctAnswers = arguments?.getInt(ARG_CORRECT_ANSWERS, 0) ?: 0
        val totalQuestions = arguments?.getInt(ARG_TOTAL_QUESTIONS, 0) ?: 0

        binding.tvResultTitle.text = "Тест завершён"
        binding.tvResultSummary.text = "Пользователь: $login\nВерных ответов: $correctAnswers / $totalQuestions"

        binding.btnRetry.setOnClickListener {
            (requireActivity() as MainActivity).openLoginScreen()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    companion object {
        private const val ARG_LOGIN = "arg_login"
        private const val ARG_CORRECT_ANSWERS = "arg_correct_answers"
        private const val ARG_TOTAL_QUESTIONS = "arg_total_questions"

        fun newInstance(login: String, correctAnswers: Int, totalQuestions: Int): ResultFragment {
            return ResultFragment().apply {
                arguments = Bundle().apply {
                    putString(ARG_LOGIN, login)
                    putInt(ARG_CORRECT_ANSWERS, correctAnswers)
                    putInt(ARG_TOTAL_QUESTIONS, totalQuestions)
                }
            }
        }
    }
}
