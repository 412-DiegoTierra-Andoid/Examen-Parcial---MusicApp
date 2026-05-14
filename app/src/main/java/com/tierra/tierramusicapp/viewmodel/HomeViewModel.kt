package com.tierra.tierramusicapp.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.tierra.tierramusicapp.model.Album
import com.tierra.tierramusicapp.repository.MusicRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

/** UI state for the Home screen */
sealed class HomeUiState {
    object Loading : HomeUiState()
    data class Success(val albums: List<Album>) : HomeUiState()
    data class Error(val message: String) : HomeUiState()
}

/**
 * ViewModel for HomeScreen - fetches albums list.
 */
class HomeViewModel : ViewModel() {

    private val repository = MusicRepository()

    private val _uiState = MutableStateFlow<HomeUiState>(HomeUiState.Loading)
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    init {
        loadAlbums()
    }

    fun loadAlbums() {
        viewModelScope.launch {
            _uiState.value = HomeUiState.Loading
            try {
                val albums = repository.getAlbums()
                _uiState.value = HomeUiState.Success(albums)
            } catch (e: Exception) {
                _uiState.value = HomeUiState.Error(
                    e.message ?: "Unknown error occurred"
                )
            }
        }
    }
}
