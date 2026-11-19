package homework.DZ_13

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import homework.R
import homework.databinding.FragmentDz13ItemListBinding

class ItemListFragment : Fragment() {

    private var _binding: FragmentDz13ItemListBinding? = null
    private val binding get() = _binding!!

    private val itemList = mutableListOf<ListItem>()
    private lateinit var itemAdapter: ItemAdapter
    private var newItemCounter = 1

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentDz13ItemListBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        initSampleData()
        setupRecyclerView()
        setupFAB()
    }

    private fun initSampleData() {
        if (itemList.isNotEmpty()) return

        itemList.add(
            ListItem.Featured(
                id = 101L,
                title = "Главный анонс: Релиз Android 16",
                subtitle = "Обзор всех новых возможностей API 36, изменений в UI и системных обновлениях.",
                badgeText = getString(R.string.dz13_badge_featured),
                imageRes = R.drawable.ic_card_image_banner,
                isFavorite = true
            )
        )
        itemList.add(
            ListItem.Standard(
                id = 102L,
                title = "Основы ViewBinding в Android",
                subtitle = "Как безопасно и быстро взаимодействовать с представлениями без findViewById.",
                imageRes = R.drawable.ic_card_image_article,
                isFavorite = false
            )
        )
        itemList.add(
            ListItem.Tip(
                id = 103L,
                title = "Совет: используйте DiffUtil для эффективного обновления списка",
                author = "Разработчик: Kotlin Team",
                iconRes = R.drawable.ic_card_image_tip,
                isFavorite = true
            )
        )
        itemList.add(
            ListItem.Standard(
                id = 104L,
                title = "Работа с CardView и Elevation",
                subtitle = "Настройка скруглений, теней и фоновых цветов у карточек в Material Design.",
                imageRes = R.drawable.ic_card_image_article,
                isFavorite = false
            )
        )
        itemList.add(
            ListItem.Tip(
                id = 105L,
                title = "Совет: оптимизируйте разметку с помощью ConstraintLayout",
                author = "Разработчик: Google Android UI",
                iconRes = R.drawable.ic_card_image_tip,
                isFavorite = false
            )
        )
        itemList.add(
            ListItem.Featured(
                id = 106L,
                title = "Material Design 3 Components",
                subtitle = "Руководство по применению FloatingActionButton, TopAppBar и CardView.",
                badgeText = "NEW",
                imageRes = R.drawable.ic_card_image_banner,
                isFavorite = false
            )
        )
    }

    private fun setupRecyclerView() {
        itemAdapter = ItemAdapter(
            items = itemList,
            onItemClick = { item ->
                Toast.makeText(
                    requireContext(),
                    "Нажата карточка: ${item.title}",
                    Toast.LENGTH_SHORT
                ).show()
            },
            onFavoriteClick = { item ->
                val status = if (item.isFavorite) "в Избранном" else "удалено из Избранного"
                Toast.makeText(
                    requireContext(),
                    getString(R.string.dz13_fav_toggled, status),
                    Toast.LENGTH_SHORT
                ).show()
            }
        )

        binding.recyclerView.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = itemAdapter
        }
    }

    private fun setupFAB() {
        binding.fabAdd.setOnClickListener {
            val newItem = ListItem.Standard(
                id = System.currentTimeMillis(),
                title = "Новая статья #${newItemCounter}",
                subtitle = "Добавлена пользователем через FAB кнопку в реальном времени.",
                imageRes = R.drawable.ic_card_image_article,
                isFavorite = false
            )

            itemList.add(newItem)
            val insertedPosition = itemList.size - 1
            itemAdapter.notifyItemInserted(insertedPosition)
            binding.recyclerView.smoothScrollToPosition(insertedPosition)

            Toast.makeText(
                requireContext(),
                getString(R.string.dz13_item_added, newItemCounter),
                Toast.LENGTH_SHORT
            ).show()

            newItemCounter++
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
