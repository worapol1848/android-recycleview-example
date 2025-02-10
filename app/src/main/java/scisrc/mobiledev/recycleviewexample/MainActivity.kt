package scisrc.mobiledev.recycleviewexample

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.DefaultItemAnimator
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import androidx.recyclerview.widget.StaggeredGridLayoutManager
import com.google.android.material.button.MaterialButtonToggleGroup

class MainActivity : AppCompatActivity() {
    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: ItemAdapter
    private lateinit var toggleGroup: MaterialButtonToggleGroup

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        recyclerView = findViewById(R.id.recyclerView)
        toggleGroup = findViewById(R.id.layoutToggleGroup)

        // Create sample data
        val items = createSampleData()

        // Initialize adapter
        adapter = ItemAdapter(items)
        recyclerView.adapter = adapter

        // Set up layout toggles
        setupLayoutToggles()
    }

    private fun setupLayoutToggles() {
        toggleGroup.addOnButtonCheckedListener { _, checkedId, isChecked ->
            if (isChecked) {
                when (checkedId) {
                    R.id.btnLinear -> setLinearLayout()
                    R.id.btnGrid -> setGridLayout()
                    R.id.btnStaggered -> setStaggeredLayout()
                    R.id.btnCustom -> setCustomLayout()
                }
            }
        }

        // Set initial layout
        toggleGroup.check(R.id.btnLinear)
    }

    private fun setLinearLayout() {
        // Vertical linear layout
        recyclerView.layoutManager = LinearLayoutManager(this)

        // Optional: Horizontal linear layout
        /* recyclerView.layoutManager = LinearLayoutManager(this).apply {
            orientation = LinearLayoutManager.HORIZONTAL
        } */

        recyclerView.itemAnimator = DefaultItemAnimator().apply {
            addDuration = 300
            removeDuration = 300
            moveDuration = 300
            changeDuration = 300
        }
    }

    private fun setGridLayout() {
        val gridLayoutManager = GridLayoutManager(this, 2)

        // Optional: Set span size lookup for header/footer
        gridLayoutManager.spanSizeLookup = object : GridLayoutManager.SpanSizeLookup() {
            override fun getSpanSize(position: Int): Int {
                return when (position) {
                    0 -> 2  // Header takes full width
                    adapter.itemCount - 1 -> 2  // Footer takes full width
                    else -> 1  // Normal items take one column
                }
            }
        }

        recyclerView.layoutManager = gridLayoutManager
    }

    private fun setStaggeredLayout() {
        recyclerView.layoutManager = StaggeredGridLayoutManager(
            2, StaggeredGridLayoutManager.VERTICAL
        ).apply {
            gapStrategy = StaggeredGridLayoutManager.GAP_HANDLING_MOVE_ITEMS_BETWEEN_SPANS
        }
    }

    private fun setCustomLayout() {
        recyclerView.layoutManager = CustomLayoutManager()
    }

    private fun createSampleData(): List<Item> {
        return List(20) { index ->
            Item(
                id = index,
                title = "Item $index",
                description = "Description for item $index",
                imageUrl = "https://picsum.photos/200/300?random=$index"
            )
        }
    }
}