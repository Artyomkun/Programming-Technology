package homework.DZ_8

import android.os.Bundle
import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import homework.R

class MainActivity : FragmentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_dz8)

        if (savedInstanceState == null) {
            openLoginScreen()
        }
    }

    fun openLoginScreen() {
        showFragment(LoginFragment())
    }

    fun openQuizScreen() {
        showFragment(QuizFragment())
    }

    fun openResultScreen(login: String, correctAnswers: Int, totalQuestions: Int) {
        val fragment = ResultFragment.newInstance(login, correctAnswers, totalQuestions)
        showFragment(fragment)
    }

    private fun showFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, fragment)
            .commit()
    }
}
