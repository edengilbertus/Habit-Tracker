package com.carthigan.again.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid
import androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridCells
import androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridItemSpan
import androidx.compose.foundation.lazy.staggeredgrid.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.carthigan.again.data.PhotoGroup

/**
 * Staggered masonry-style grid for photos grouped by date
 * Uses LazyVerticalStaggeredGrid for performance with proper item keys
 */
@Composable
fun StaggeredPhotoGrid(
    photoGroups: List<PhotoGroup>,
    onPhotoClick: (String) -> Unit = {},
    modifier: Modifier = Modifier,
    contentPadding: PaddingValues = PaddingValues(0.dp)
) {
    LazyVerticalStaggeredGrid(
        columns = StaggeredGridCells.Fixed(2),
        modifier = modifier.fillMaxSize(),
        contentPadding = contentPadding,
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalItemSpacing = 12.dp
    ) {
        photoGroups.forEach { group ->
            // Date header spans full width
            item(
                key = "header_${group.date}",
                span = StaggeredGridItemSpan.FullLine
            ) {
                DateSectionHeader(
                    date = group.date,
                    modifier = Modifier.fillMaxWidth()
                )
            }
            
            // Photos in staggered layout
            items(
                items = group.photos,
                key = { photo -> photo.id }
            ) { photo ->
                PhotoCard(
                    photo = photo,
                    onClick = { onPhotoClick(photo.id) }
                )
            }
        }
    }
}
