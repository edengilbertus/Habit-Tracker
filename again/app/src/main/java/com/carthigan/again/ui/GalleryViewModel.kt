package com.carthigan.again.ui

import androidx.lifecycle.ViewModel
import com.carthigan.again.data.GalleryUiState
import com.carthigan.again.data.SamplePhotos
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

/**
 * ViewModel for the Photo Gallery
 * Manages the UI state with StateFlow following unidirectional data flow
 */
class GalleryViewModel : ViewModel() {
    
    private val _uiState = MutableStateFlow<GalleryUiState>(GalleryUiState.Loading)
    val uiState: StateFlow<GalleryUiState> = _uiState.asStateFlow()
    
    init {
        loadPhotos()
    }
    
    private fun loadPhotos() {
        // In a real app, this would fetch from a repository
        // For now, using sample data
        _uiState.value = GalleryUiState.Success(
            photoGroups = SamplePhotos.getPhotoGroups(),
            videoCount = SamplePhotos.VIDEO_COUNT,
            photoCount = SamplePhotos.PHOTO_COUNT
        )
    }
    
    fun onPhotoClick(photoId: String) {
        // Handle photo click - could navigate to detail view
    }
    
    fun onSearchClick() {
        // Handle search click
    }
    
    fun onMapsClick() {
        // Handle maps click
    }
    
    fun onUploadClick() {
        // Handle upload click - would open image picker
    }
    
    fun refresh() {
        _uiState.value = GalleryUiState.Loading
        loadPhotos()
    }
}
