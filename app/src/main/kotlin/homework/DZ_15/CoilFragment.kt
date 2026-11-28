package homework.DZ_15

import android.widget.ImageView
import coil.load
import homework.R

class CoilFragment : ImageLibraryFragment() {

    override val libraryName = R.string.dz15_coil
    override val imageDescription = R.string.dz15_coil_caption
    override val imageUrl =
        "https://images.unsplash.com/photo-1441974231531-c6227db76b6e?w=1200&auto=format&fit=crop"

    override fun loadImage(imageView: ImageView, url: String) {
        imageView.load(url) {
            crossfade(true)
            placeholder(R.drawable.ic_card_image_banner)
            error(R.drawable.ic_card_image_banner)
            listener(
                onSuccess = { _, _ ->
                    onImageLoaded()
                },
                onError = { _, _ ->
                    onImageLoadFailed()
                }
            )
        }
    }
}
