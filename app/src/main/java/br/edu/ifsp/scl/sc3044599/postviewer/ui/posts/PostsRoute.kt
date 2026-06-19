package br.edu.ifsp.scl.sc3044599.postviewer.ui.posts

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun PostsRoute(
    onPostClick: (Int) -> Unit,
    viewModel: PostsViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    PostsScreen(
        uiState = uiState,
        onPostClick = onPostClick,
        onRetryClick = viewModel::loadPosts,
        onSearchChange = viewModel::searchPosts
    )
}