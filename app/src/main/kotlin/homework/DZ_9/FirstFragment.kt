package homework.DZ_9

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.airbnb.lottie.LottieDrawable
import homework.R
import homework.databinding.FragmentDz9FirstBinding

class FirstFragment : Fragment() {

    private var _binding: FragmentDz9FirstBinding? = null
    private val binding get() = checkNotNull(_binding) { "Binding is destroyed" }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentDz9FirstBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.lottieAnimation.animate()
        binding.lottieAnimation.repeatMode = LottieDrawable.RESTART
        binding.lottieAnimation.repeatCount = LottieDrawable.INFINITE

        binding.btnToSecond.setOnClickListener {
            val bundle = Bundle().apply {
                putString("arg_message", "Привет из Главного фрагмента с Lottie!")
            }
            findNavController().navigate(R.id.action_dz9First_to_dz9Second, bundle)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        binding.lottieAnimation.cancelAnimation()
        _binding = null
    }
}