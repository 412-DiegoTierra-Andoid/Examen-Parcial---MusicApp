package com.tierra.tierramusicapp.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.tierra.tierramusicapp.model.Album
import com.tierra.tierramusicapp.repository.MusicRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed class DetailUiState {
    object Loading : DetailUiState()
    data class Success(val album: Album) : DetailUiState()
    data class Error(val message: String) : DetailUiState()
}

class DetailViewModel : ViewModel() {

    private val repository = MusicRepository()

    private val _uiState = MutableStateFlow<DetailUiState>(DetailUiState.Loading)
    val uiState: StateFlow<DetailUiState> = _uiState.asStateFlow()

    /** albumId is now a String (MongoDB ObjectId) */
    fun loadAlbum(id: String) {
        viewModelScope.launch {
            _uiState.value = DetailUiState.Loading
            try {
                val album = repository.getAlbumById(id)
                _uiState.value = DetailUiState.Success(album)
            } catch (e: Exception) {
                _uiState.value = DetailUiState.Error(
                    e.message ?: "Unknown error occurred"
                )
            }
        }
    }
}
