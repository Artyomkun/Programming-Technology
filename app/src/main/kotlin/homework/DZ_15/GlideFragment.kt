package homework.DZ_15

import android.graphics.drawable.Drawable
import android.widget.ImageView
import com.bumptech.glide.Glide
import com.bumptech.glide.load.DataSource
import com.bumptech.glide.load.engine.GlideException
import com.bumptech.glide.request.RequestListener
import com.bumptech.glide.request.target.Target
import homework.R

class GlideFragment : ImageLibraryFragment() {

    override val libraryName = R.string.dz15_glide
    override val imageDescription = R.string.dz15_glide_caption
    override val imageUrl =
        "https://images.unsplash.com/photo-1470770841072-f978cf4d019e?w=1200&auto=format&fit=crop"

    override fun loadImage(imageView: ImageView, url: String) {
        Glide.with(this)
            .load(url)
            .centerCrop()
            .placeholder(R.drawable.ic_card_image_banner)
            .error(R.drawable.ic_card_image_banner)
            .listener(object : RequestListener<Drawable> {
                override fun onLoadFailed(
                    error: GlideException?,
                    model: Any?,
                    target: Target<Drawable>,
                    isFirstResource: Boolean
                ): Boolean {
                    onImageLoadFailed()
                    return false
                }

                override fun onResourceReady(
                    resource: Drawable,
                    model: Any,
                    target: Target<Drawable>?,
                    dataSource: DataSource,
                    isFirstResource: Boolean
                ): Boolean {
                    onImageLoaded()
                    return false
                }
            })
            .into(imageView)
    }
}
