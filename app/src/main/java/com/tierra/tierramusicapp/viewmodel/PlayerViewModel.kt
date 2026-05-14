package com.tierra.tierramusicapp.viewmodel

import androidx.lifecycle.ViewModel
import com.tierra.tierramusicapp.model.Album
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

/**
 * Shared ViewModel for the mini player.
 * Activity-scoped so it survives navigation between screens.
 */
class PlayerViewModel : ViewModel() {

    private val _currentAlbum = MutableStateFlow<Album?>(null)
    val currentAlbum: StateFlow<Album?> = _currentAlbum.asStateFlow()

    private val _isPlaying = MutableStateFlow(false)
    val isPlaying: StateFlow<Boolean> = _isPlaying.asStateFlow()

    /** Update the currently selected album (auto-plays) */
    fun selectAlbum(album: Album) {
        _currentAlbum.value = album
        _isPlaying.value = true
    }

    /** Toggle play / pause */
    fun togglePlayPause() {
        _isPlaying.value = !_isPlaying.value
    }
}
