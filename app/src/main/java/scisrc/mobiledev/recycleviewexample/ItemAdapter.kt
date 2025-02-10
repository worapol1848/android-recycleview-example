package scisrc.mobiledev.recycleviewexample

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide

class ItemAdapter(
    private val items: List<Item>
) : RecyclerView.Adapter<ItemAdapter.ViewHolder>() {

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val imageView: ImageView = itemView.findViewById(R.id.itemImage)
        private val titleView: TextView = itemView.findViewById(R.id.itemTitle)
        private val descriptionView: TextView = itemView.findViewById(R.id.itemDescription)

        fun bind(item: Item) {
            titleView.text = item.title
            descriptionView.text = item.description

            // Load image using your preferred image loading library
            // Example using Glide:
            Glide.with(itemView.context)
                .load(item.imageUrl)
                .into(imageView)
            
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_view, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(items[position])
    }

    override fun getItemCount() = items.size
}