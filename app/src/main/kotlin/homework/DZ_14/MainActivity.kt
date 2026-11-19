package homework.DZ_14

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import homework.R
import homework.databinding.ActivityDz14Binding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDz14Binding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDz14Binding.inflate(layoutInflater)
        setContentView(binding.root)

        if (savedInstanceState == null) {
            supportFragmentManager.beginTransaction().replace(R.id.fragment_container, TaskListFragment()).commit()
        }
    }
}
