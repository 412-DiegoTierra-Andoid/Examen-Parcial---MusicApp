package com.tierra.tierramusicapp.model

import com.google.gson.annotations.SerializedName
import java.io.Serializable

/**
 * Album data model - maps fields from the Music API.
 * Uses @SerializedName to handle different API field name conventions.
 */
data class Album(
    val id: String = "",   // MongoDB ObjectId — the API returns a String, NOT an Int
    val title: String = "",
    val artist: String = "",

    // The API may return the image URL under different field names
    @SerializedName("cover")       val cover: String = "",
    @SerializedName("image_url")   val imageUrl: String = "",
    @SerializedName("image")       val image: String = "",

    val description: String = "",
    val genre: String = ""
) : Serializable {

    /**
     * Returns the best available image URL from multiple possible field names.
     */
    fun getCoverUrl(): String = when {
        cover.isNotEmpty()    -> cover
        imageUrl.isNotEmpty() -> imageUrl
        image.isNotEmpty()    -> image
        else                  -> ""
    }
}
