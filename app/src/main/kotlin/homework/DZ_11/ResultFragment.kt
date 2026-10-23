package homework.DZ_11

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.fragment.app.Fragment
import homework.R

class ResultFragment : Fragment() {
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View = inflater.inflate(R.layout.fragment_dz11_result, container, false)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val activity = requireActivity() as MainActivity
        view.findViewById<TextView>(R.id.dz11_result_title).text = activity.resultTitle()
        view.findViewById<TextView>(R.id.dz11_result_score).text =
            getString(R.string.dz11_score, activity.score, QuizQuestions.all.size * 2)
        view.findViewById<TextView>(R.id.dz11_result_description).text =
            activity.resultDescription()
        view.findViewById<TextView>(R.id.dz11_answer_summary).text = activity.answerSummary()
        view.findViewById<Button>(R.id.dz11_restart_button).setOnClickListener {
            activity.restartQuiz()
        }
    }
}
