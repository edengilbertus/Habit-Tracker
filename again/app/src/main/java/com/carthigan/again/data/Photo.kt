package com.carthigan.again.data

import java.time.LocalDate

/**
 * Represents a photo in the gallery
 * @param id Unique identifier
 * @param imageUrl URL to the photo image
 * @param date Date the photo was uploaded
 * @param aspectRatio Width/Height ratio for proper grid layout
 */
data class Photo(
    val id: String,
    val imageUrl: String,
    val date: LocalDate,
    val aspectRatio: Float = 1f
)

/**
 * Groups photos by date for section headers
 */
data class PhotoGroup(
    val date: LocalDate,
    val photos: List<Photo>
)

/**
 * UI State for the gallery
 */
sealed interface GalleryUiState {
    data object Loading : GalleryUiState
    data class Success(
        val photoGroups: List<PhotoGroup>,
        val videoCount: Int,
        val photoCount: Int
    ) : GalleryUiState
    data class Error(val message: String) : GalleryUiState
}
