package homework.DZ_15

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.viewpager2.adapter.FragmentStateAdapter
import com.google.android.material.navigation.NavigationBarView
import homework.R
import homework.databinding.ActivityDz15Binding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDz15Binding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDz15Binding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.viewPager.adapter = ImageLibraryPagerAdapter(this)
        binding.viewPager.offscreenPageLimit = 2

        binding.bottomNavigation.setOnItemSelectedListener(
            NavigationBarView.OnItemSelectedListener { item ->
                val page = when (item.itemId) {
                    R.id.navigation_glide -> 0
                    R.id.navigation_picasso -> 1
                    R.id.navigation_coil -> 2
                    else -> return@OnItemSelectedListener false
                }
                binding.viewPager.currentItem = page
                true
            }
        )

        binding.viewPager.registerOnPageChangeCallback(
            object : androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback() {
                override fun onPageSelected(position: Int) {
                    binding.bottomNavigation.selectedItemId = when (position) {
                        1 -> R.id.navigation_picasso
                        2 -> R.id.navigation_coil
                        else -> R.id.navigation_glide
                    }
                }
            }
        )
    }

    private class ImageLibraryPagerAdapter(activity: AppCompatActivity) :
        FragmentStateAdapter(activity) {

        override fun getItemCount(): Int = 3

        override fun createFragment(position: Int) = when (position) {
            0 -> GlideFragment()
            1 -> PicassoFragment()
            2 -> CoilFragment()
            else -> throw IllegalArgumentException("Unknown page: $position")
        }
    }
}
