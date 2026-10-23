package homework.DZ_9

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import homework.R
import homework.databinding.FragmentDz9ThirdBinding

class ThirdFragment : Fragment() {

    private var _binding: FragmentDz9ThirdBinding? = null
    private val binding get() = checkNotNull(_binding) { "Binding is destroyed" }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentDz9ThirdBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.btnBackToFirst.setOnClickListener {
            findNavController().popBackStack(R.id.dz9First, false)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}