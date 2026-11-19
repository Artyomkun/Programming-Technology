package homework.DZ_13

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import homework.R
import homework.databinding.ItemDz13FeaturedBinding
import homework.databinding.ItemDz13StandardBinding
import homework.databinding.ItemDz13TipBinding

class ItemAdapter(
    private val items: MutableList<ListItem>,
    private val onItemClick: (ListItem) -> Unit,
    private val onFavoriteClick: (ListItem) -> Unit
) : RecyclerView.Adapter<RecyclerView.ViewHolder>() {

    companion object {
        private const val TYPE_STANDARD = 1
        private const val TYPE_FEATURED = 2
        private const val TYPE_TIP = 3
    }

    override fun getItemViewType(position: Int): Int {
        return when (items[position]) {
            is ListItem.Standard -> TYPE_STANDARD
            is ListItem.Featured -> TYPE_FEATURED
            is ListItem.Tip -> TYPE_TIP
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        return when (viewType) {
            TYPE_STANDARD -> {
                val binding = ItemDz13StandardBinding.inflate(inflater, parent, false)
                StandardViewHolder(binding)
            }
            TYPE_FEATURED -> {
                val binding = ItemDz13FeaturedBinding.inflate(inflater, parent, false)
                FeaturedViewHolder(binding)
            }
            TYPE_TIP -> {
                val binding = ItemDz13TipBinding.inflate(inflater, parent, false)
                TipViewHolder(binding)
            }
            else -> throw IllegalArgumentException("Unknown viewType: $viewType")
        }
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        val item = items[position]
        when (holder) {
            is StandardViewHolder -> holder.bind(item as ListItem.Standard)
            is FeaturedViewHolder -> holder.bind(item as ListItem.Featured)
            is TipViewHolder -> holder.bind(item as ListItem.Tip)
        }
    }

    override fun getItemCount(): Int = items.size

    inner class StandardViewHolder(
        private val binding: ItemDz13StandardBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(item: ListItem.Standard) {
            binding.tvTitle.text = item.title
            binding.tvSubtitle.text = item.subtitle
            binding.ivImage.setImageResource(item.imageRes)

            val favIconRes = if (item.isFavorite) R.drawable.ic_heart_filled else R.drawable.ic_heart_outline
            binding.ivFavorite.setImageResource(favIconRes)

            binding.root.setOnClickListener { onItemClick(item) }
            binding.ivFavorite.setOnClickListener {
                item.isFavorite = !item.isFavorite
                notifyItemChanged(bindingAdapterPosition)
                onFavoriteClick(item)
            }
        }
    }

    inner class FeaturedViewHolder(
        private val binding: ItemDz13FeaturedBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(item: ListItem.Featured) {
            binding.tvTitle.text = item.title
            binding.tvSubtitle.text = item.subtitle
            binding.tvBadge.text = item.badgeText
            binding.ivBanner.setImageResource(item.imageRes)

            val favIconRes = if (item.isFavorite) R.drawable.ic_star_filled else R.drawable.ic_heart_outline
            binding.ivFavorite.setImageResource(favIconRes)

            binding.root.setOnClickListener { onItemClick(item) }
            binding.ivFavorite.setOnClickListener {
                item.isFavorite = !item.isFavorite
                notifyItemChanged(bindingAdapterPosition)
                onFavoriteClick(item)
            }
        }
    }

    inner class TipViewHolder(
        private val binding: ItemDz13TipBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(item: ListItem.Tip) {
            binding.tvTitle.text = item.title
            binding.tvAuthor.text = item.author
            binding.ivIcon.setImageResource(item.iconRes)

            val favIconRes = if (item.isFavorite) R.drawable.ic_heart_filled else R.drawable.ic_heart_outline
            binding.ivFavorite.setImageResource(favIconRes)

            binding.root.setOnClickListener { onItemClick(item) }
            binding.ivFavorite.setOnClickListener {
                item.isFavorite = !item.isFavorite
                notifyItemChanged(bindingAdapterPosition)
                onFavoriteClick(item)
            }
        }
    }
}
