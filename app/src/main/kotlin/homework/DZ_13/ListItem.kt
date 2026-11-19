package homework.DZ_13

sealed class ListItem {
    abstract val id: Long
    abstract val title: String
    abstract var isFavorite: Boolean

    data class Standard(
        override val id: Long,
        override val title: String,
        val subtitle: String,
        val imageRes: Int,
        override var isFavorite: Boolean = false
    ) : ListItem()

    data class Featured(
        override val id: Long,
        override val title: String,
        val subtitle: String,
        val badgeText: String,
        val imageRes: Int,
        override var isFavorite: Boolean = false
    ) : ListItem()

    data class Tip(
        override val id: Long,
        override val title: String,
        val author: String,
        val iconRes: Int,
        override var isFavorite: Boolean = false
    ) : ListItem()
}
