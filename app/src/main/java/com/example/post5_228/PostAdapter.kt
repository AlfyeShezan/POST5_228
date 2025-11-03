package com.example.post5_228

import android.net.Uri
import android.view.*
import android.widget.*
import androidx.recyclerview.widget.RecyclerView

data class Post(
    val username: String,
    val caption: String,
    val profileImage: Int = R.drawable.ic_default_profile,
    val postImage: Int = 0,
    val imageUri: String? = null
)

class PostAdapter(
    private var posts: MutableList<Post>,
    private val onEditClick: (Int, Post) -> Unit,
    private val onDeleteClick: (Int) -> Unit
) : RecyclerView.Adapter<PostAdapter.PostViewHolder>() {

    class PostViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val ivPostProfile: ImageView = itemView.findViewById(R.id.ivPostProfile)
        val tvPostUsername: TextView = itemView.findViewById(R.id.tvPostUsername)
        val ivPostImage: ImageView = itemView.findViewById(R.id.ivPostImage)
        val tvPostCaption: TextView = itemView.findViewById(R.id.tvPostCaption)
        val ibMenu: ImageButton = itemView.findViewById(R.id.ibMenu)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PostViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_post, parent, false)
        return PostViewHolder(view)
    }

    override fun onBindViewHolder(holder: PostViewHolder, position: Int) {
        val post = posts[position]
        holder.ivPostProfile.setImageResource(post.profileImage)
        holder.tvPostUsername.text = post.username
        holder.tvPostCaption.text = post.caption

        if (post.imageUri != null) {
            holder.ivPostImage.setImageURI(Uri.parse(post.imageUri))
        } else if (post.postImage != 0) {
            holder.ivPostImage.setImageResource(post.postImage)
        } else {
            holder.ivPostImage.setImageDrawable(null)
        }

        // penting: jangan tangkap `position` di sini untuk dipakai nanti.
        holder.ibMenu.setOnClickListener { view ->
            val popup = PopupMenu(view.context, view)
            popup.menuInflater.inflate(R.menu.post_menu, popup.menu)

            popup.setOnMenuItemClickListener { item ->
                // ambil posisi saat ini dari holder (paling akurat)
                val currentPos = holder.bindingAdapterPosition
                if (currentPos == RecyclerView.NO_POSITION) return@setOnMenuItemClickListener false

                when (item.itemId) {
                    R.id.menu_edit -> {
                        // ambil post terbaru dari list berdasarkan posisi sekarang
                        val currentPost = posts[currentPos]
                        onEditClick(currentPos, currentPost)
                        true
                    }
                    R.id.menu_delete -> {
                        onDeleteClick(currentPos)
                        true
                    }
                    else -> false
                }
            }

            popup.show()
        }
    }

    override fun getItemCount(): Int = posts.size

    fun updatePost(position: Int, updatedPost: Post) {
        if (position in 0 until posts.size) {
            posts[position] = updatedPost
            notifyItemChanged(position)
        }
    }

    fun deletePost(position: Int) {
        if (position in 0 until posts.size) {
            posts.removeAt(position)
            notifyItemRemoved(position)
            // optional: notify range changed to update posisi adapter jika perlu
            notifyItemRangeChanged(position, posts.size - position)
        }
    }

    // bantu ambil username jika MainActivity mau nampil nama di toast sebelum hapus
    fun getPostUsername(position: Int): String {
        return if (position in 0 until posts.size) posts[position].username else "unknown"
    }
}
