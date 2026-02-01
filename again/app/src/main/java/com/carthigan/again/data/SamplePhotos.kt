package com.carthigan.again.data

import java.time.LocalDate

/**
 * Sample photo data with Picsum placeholder images
 * Using different seed values to get varied images
 */
object SamplePhotos {
    
    private fun picsum(seed: Int, width: Int = 400, height: Int = 400): String {
        return "https://picsum.photos/seed/$seed/$width/$height"
    }
    
    val photos = listOf(
        // October 18, 2023 photos (first group)
        Photo(
            id = "1",
            imageUrl = picsum(101, 400, 500),
            date = LocalDate.of(2023, 10, 18),
            aspectRatio = 0.8f // Taller
        ),
        Photo(
            id = "2",
            imageUrl = picsum(102, 400, 350),
            date = LocalDate.of(2023, 10, 18),
            aspectRatio = 1.14f // Slightly wide
        ),
        Photo(
            id = "3",
            imageUrl = picsum(103, 400, 400),
            date = LocalDate.of(2023, 10, 18),
            aspectRatio = 1f // Square
        ),
        Photo(
            id = "4",
            imageUrl = picsum(104, 400, 450),
            date = LocalDate.of(2023, 10, 18),
            aspectRatio = 0.89f
        ),
        Photo(
            id = "5",
            imageUrl = picsum(105, 400, 500),
            date = LocalDate.of(2023, 10, 18),
            aspectRatio = 0.8f
        ),
        Photo(
            id = "6",
            imageUrl = picsum(106, 400, 550),
            date = LocalDate.of(2023, 10, 18),
            aspectRatio = 0.73f // Taller
        ),
        
        // October 15, 2023 photos (second group)
        Photo(
            id = "7",
            imageUrl = picsum(107, 400, 400),
            date = LocalDate.of(2023, 10, 15),
            aspectRatio = 1f
        ),
        Photo(
            id = "8",
            imageUrl = picsum(108, 400, 500),
            date = LocalDate.of(2023, 10, 15),
            aspectRatio = 0.8f
        ),
        Photo(
            id = "9",
            imageUrl = picsum(109, 400, 350),
            date = LocalDate.of(2023, 10, 15),
            aspectRatio = 1.14f
        ),
        Photo(
            id = "10",
            imageUrl = picsum(110, 400, 450),
            date = LocalDate.of(2023, 10, 15),
            aspectRatio = 0.89f
        ),
        
        // October 12, 2023 photos
        Photo(
            id = "11",
            imageUrl = picsum(111, 400, 400),
            date = LocalDate.of(2023, 10, 12),
            aspectRatio = 1f
        ),
        Photo(
            id = "12",
            imageUrl = picsum(112, 400, 550),
            date = LocalDate.of(2023, 10, 12),
            aspectRatio = 0.73f
        ),
        Photo(
            id = "13",
            imageUrl = picsum(113, 400, 380),
            date = LocalDate.of(2023, 10, 12),
            aspectRatio = 1.05f
        ),
        Photo(
            id = "14",
            imageUrl = picsum(114, 400, 500),
            date = LocalDate.of(2023, 10, 12),
            aspectRatio = 0.8f
        ),
        
        // October 10, 2023 photos
        Photo(
            id = "15",
            imageUrl = picsum(115, 400, 420),
            date = LocalDate.of(2023, 10, 10),
            aspectRatio = 0.95f
        ),
        Photo(
            id = "16",
            imageUrl = picsum(116, 400, 400),
            date = LocalDate.of(2023, 10, 10),
            aspectRatio = 1f
        ),
        Photo(
            id = "17",
            imageUrl = picsum(117, 400, 480),
            date = LocalDate.of(2023, 10, 10),
            aspectRatio = 0.83f
        ),
        Photo(
            id = "18",
            imageUrl = picsum(118, 400, 360),
            date = LocalDate.of(2023, 10, 10),
            aspectRatio = 1.11f
        )
    )
    
    /**
     * Groups photos by date, sorted by most recent first
     */
    fun getPhotoGroups(): List<PhotoGroup> {
        return photos
            .groupBy { it.date }
            .map { (date, photos) -> PhotoGroup(date, photos) }
            .sortedByDescending { it.date }
    }
    
    const val VIDEO_COUNT = 140
    const val PHOTO_COUNT = 543
}
