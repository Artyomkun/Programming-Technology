package homework.DZ_13

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import homework.R
import homework.databinding.ActivityDz13Binding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDz13Binding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDz13Binding.inflate(layoutInflater)
        setContentView(binding.root)

        if (savedInstanceState == null) {
            supportFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, ItemListFragment())
                .commit()
        }
    }
}
