package br.edu.ifsp.scl.sc3044599.postviewer.ui.details

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun PostDetailsRoute(
    postId: Int,
    onBackClick: () -> Unit,
    viewModel: PostDetailsViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(postId) {
        viewModel.loadComments(postId)
    }

    PostDetailsScreen(
        uiState = uiState,
        onBackClick = onBackClick,
        onRetryClick = {
            viewModel.loadComments(postId)
        },
        onAddComment = { body ->
            viewModel.addComment(
                postId = postId,
                body = body
            )
        }
    )
}