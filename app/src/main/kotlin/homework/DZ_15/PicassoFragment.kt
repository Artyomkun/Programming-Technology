package homework.DZ_15

import android.widget.ImageView
import com.squareup.picasso.Callback
import com.squareup.picasso.Picasso
import homework.R

class PicassoFragment : ImageLibraryFragment() {

    override val libraryName = R.string.dz15_picasso
    override val imageDescription = R.string.dz15_picasso_caption
    override val imageUrl =
        "https://images.unsplash.com/photo-1500530855697-b586d89ba3ee?w=1200&auto=format&fit=crop"

    override fun loadImage(imageView: ImageView, url: String) {
        Picasso.get()
            .load(url)
            .fit()
            .centerCrop()
            .placeholder(R.drawable.ic_card_image_banner)
            .error(R.drawable.ic_card_image_banner)
            .into(imageView, object : Callback {
                override fun onSuccess() {
                    onImageLoaded()
                }

                override fun onError(error: Exception?) {
                    onImageLoadFailed()
                }
            })
    }
}
