package homework.DZ_9

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import homework.R
import homework.databinding.FragmentDz9SecondBinding

class SecondFragment : Fragment() {

    private var _binding: FragmentDz9SecondBinding? = null
    private val binding get() = checkNotNull(_binding) { "Binding is destroyed" }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentDz9SecondBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val message = arguments?.getString("arg_message") ?: "Аргументы не переданы"
        binding.tvReceivedMessage.text = message

        binding.btnToThird.setOnClickListener {
            findNavController().navigate(R.id.action_dz9Second_to_dz9Third)
        }

        binding.btnBack.setOnClickListener {
            findNavController().popBackStack()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}