package com.carthigan.again.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.carthigan.again.data.GalleryUiState
import com.carthigan.again.ui.GalleryViewModel
import com.carthigan.again.ui.components.FloatingBottomBar
import com.carthigan.again.ui.components.GalleryTopBar
import com.carthigan.again.ui.components.MediaStatsRow
import com.carthigan.again.ui.components.StaggeredPhotoGrid

/**
 * Main Photo Gallery Screen
 * Composes all components following the design with proper state management
 */
@Composable
fun PhotoGalleryScreen(
    viewModel: GalleryViewModel = viewModel(),
    modifier: Modifier = Modifier
) {
    val uiState by viewModel.uiState.collectAsState()
    val isDarkTheme = isSystemInDarkTheme()
    
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .statusBarsPadding()
    ) {
        Column(
            modifier = Modifier.fillMaxSize()
        ) {
            // Top Bar
            GalleryTopBar(
                title = "Photo Gallery",
                onBackClick = { /* Navigate back */ },
                onMenuClick = { /* Show menu */ }
            )
            
            // Content based on state
            when (val state = uiState) {
                is GalleryUiState.Loading -> {
                    LoadingContent()
                }
                is GalleryUiState.Success -> {
                    // Stats Row
                    MediaStatsRow(
                        videoCount = state.videoCount,
                        photoCount = state.photoCount
                    )
                    
                    // Photo Grid
                    StaggeredPhotoGrid(
                        photoGroups = state.photoGroups,
                        onPhotoClick = viewModel::onPhotoClick,
                        contentPadding = PaddingValues(
                            start = 16.dp,
                            end = 16.dp,
                            bottom = 120.dp // Space for floating bar
                        ),
                        modifier = Modifier.weight(1f)
                    )
                }
                is GalleryUiState.Error -> {
                    ErrorContent(message = state.message)
                }
            }
        }
        
        // Floating Bottom Bar - positioned at bottom center
        AnimatedVisibility(
            visible = uiState is GalleryUiState.Success,
            enter = slideInVertically(
                initialOffsetY = { it },
                animationSpec = spring(
                    dampingRatio = Spring.DampingRatioMediumBouncy,
                    stiffness = Spring.StiffnessLow
                )
            ) + fadeIn(),
            exit = slideOutVertically(
                targetOffsetY = { it }
            ) + fadeOut(),
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .navigationBarsPadding()
                .padding(bottom = 24.dp)
        ) {
            FloatingBottomBar(
                onSearchClick = viewModel::onSearchClick,
                onMapsClick = viewModel::onMapsClick,
                isDarkTheme = isDarkTheme
            )
        }
        
        // FAB for upload
        AnimatedVisibility(
            visible = uiState is GalleryUiState.Success,
            enter = scaleIn(
                animationSpec = spring(
                    dampingRatio = Spring.DampingRatioMediumBouncy,
                    stiffness = Spring.StiffnessMedium
                )
            ) + fadeIn(),
            exit = scaleOut() + fadeOut(),
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .navigationBarsPadding()
                .padding(end = 16.dp, bottom = 100.dp)
        ) {
            FloatingActionButton(
                onClick = viewModel::onUploadClick,
                shape = CircleShape,
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = MaterialTheme.colorScheme.onPrimary,
                modifier = Modifier.size(56.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = "Upload Photo",
                    modifier = Modifier.size(24.dp)
                )
            }
        }
    }
}

@Composable
private fun LoadingContent() {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        CircularProgressIndicator(
            color = MaterialTheme.colorScheme.primary
        )
    }
}

@Composable
private fun ErrorContent(message: String) {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = message,
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.error
        )
    }
}
