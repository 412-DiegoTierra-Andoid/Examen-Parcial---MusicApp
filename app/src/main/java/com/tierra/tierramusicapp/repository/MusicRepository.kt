package com.tierra.tierramusicapp.repository

import com.tierra.tierramusicapp.model.Album
import com.tierra.tierramusicapp.network.RetrofitInstance

class MusicRepository {

    private val api = RetrofitInstance.api

    suspend fun getAlbums(): List<Album> = api.getAlbums()

    /** id is a String (MongoDB ObjectId) */
    suspend fun getAlbumById(id: String): Album = api.getAlbumById(id)
}
