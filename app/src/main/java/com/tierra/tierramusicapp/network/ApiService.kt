package com.tierra.tierramusicapp.network

import com.tierra.tierramusicapp.model.Album
import retrofit2.http.GET
import retrofit2.http.Path

/**
 * Retrofit API interface for the Music API.
 * Base URL: https://musicapi.pjasoft.com/
 * NOTE: Album IDs are MongoDB ObjectId Strings, not Ints.
 */
interface ApiService {

    @GET("api/albums")
    suspend fun getAlbums(): List<Album>

    @GET("api/albums/{id}")
    suspend fun getAlbumById(@Path("id") id: String): Album
}
