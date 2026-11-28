package homework.DZ_15

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import homework.R
import homework.databinding.FragmentDz15ImageBinding

abstract class ImageLibraryFragment : Fragment() {

    private var _binding: FragmentDz15ImageBinding? = null
    protected val binding get() = checkNotNull(_binding)

    protected abstract val libraryName: Int
    protected abstract val imageDescription: Int
    protected abstract val imageUrl: String

    protected abstract fun loadImage(imageView: android.widget.ImageView, url: String)

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentDz15ImageBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.tvLibrary.text = getString(libraryName)
        binding.tvCaption.text = getString(imageDescription)
        binding.progressIndicator.visibility = View.VISIBLE
        binding.tvImageError.visibility = View.GONE

        loadImage(binding.imageView, imageUrl)
    }

    protected fun onImageLoaded() {
        _binding?.let {
            it.progressIndicator.visibility = View.GONE
            it.tvImageError.visibility = View.GONE
        }
    }

    protected fun onImageLoadFailed() {
        _binding?.let {
            it.progressIndicator.visibility = View.GONE
            it.tvImageError.visibility = View.VISIBLE
        }
    }

    override fun onDestroyView() {
        _binding = null
        super.onDestroyView()
    }
}
