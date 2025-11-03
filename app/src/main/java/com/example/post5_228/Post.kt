data class Post(
    val username: String,
    val caption: String,
    val imageUri: String? = null, // untuk gambar dari gallery
    val postImage: Int = 0        // untuk gambar dari drawable
)
