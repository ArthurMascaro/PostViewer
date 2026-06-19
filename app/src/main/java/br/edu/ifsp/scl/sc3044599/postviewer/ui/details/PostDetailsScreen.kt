package br.edu.ifsp.scl.sc3044599.postviewer.ui.details

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import br.edu.ifsp.scl.sc3044599.postviewer.ui.theme.PostViewerTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PostDetailsScreen(
    uiState: PostDetailsUiState,
    onBackClick: () -> Unit,
    onRetryClick: () -> Unit,
    onAddComment: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    Scaffold(
        modifier = modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                title = {
                    Text(text = "Comentários")
                },
                navigationIcon = {
                    TextButton(onClick = onBackClick) {
                        Text(text = "Voltar")
                    }
                }
            )
        },
        bottomBar = {
            if (!uiState.isLoading && uiState.errorMessage == null) {
                AddCommentForm(
                    onAddComment = onAddComment
                )
            }
        }
    ) { innerPadding ->
        PostDetailsContent(
            uiState = uiState,
            onRetryClick = onRetryClick,
            modifier = Modifier.padding(innerPadding)
        )
    }
}

@Composable
private fun PostDetailsContent(
    uiState: PostDetailsUiState,
    onRetryClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    when {
        uiState.isLoading -> {
            LoadingContent(modifier)
        }

        uiState.errorMessage != null -> {
            ErrorContent(
                message = uiState.errorMessage,
                onRetryClick = onRetryClick,
                modifier = modifier
            )
        }

        uiState.comments.isEmpty() -> {
            EmptyContent(modifier)
        }

        else -> {
            CommentsList(
                comments = uiState.comments,
                modifier = modifier
            )
        }
    }
}

@Composable
private fun LoadingContent(
    modifier: Modifier = Modifier
) {
    Box(
        contentAlignment = Alignment.Center,
        modifier = modifier.fillMaxSize()
    ) {
        CircularProgressIndicator()
    }
}

@Composable
private fun ErrorContent(
    message: String,
    onRetryClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        contentAlignment = Alignment.Center,
        modifier = modifier.fillMaxSize()
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.padding(24.dp)
        ) {
            Text(text = message)

            Spacer(modifier = Modifier.height(16.dp))

            Button(onClick = onRetryClick) {
                Text(text = "Tentar novamente")
            }
        }
    }
}

@Composable
private fun EmptyContent(
    modifier: Modifier = Modifier
) {
    Box(
        contentAlignment = Alignment.Center,
        modifier = modifier.fillMaxSize()
    ) {
        Text(text = "Nenhum comentário encontrado.")
    }
}

@Composable
private fun CommentsList(
    comments: List<CommentUiModel>,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        modifier = modifier.fillMaxSize()
    ) {
        items(
            items = comments,
            key = { comment ->
                "${comment.isLocal}-${comment.id}"
            }
        ) { comment ->
            CommentItem(comment = comment)
        }
    }
}

@Preview(
    showBackground = true
)
@Composable
private fun PostDetailsScreenPreview() {
    PostViewerTheme {
        PostDetailsScreen(
            uiState = PostDetailsUiState(
                isLoading = false,
                comments = listOf(
                    CommentUiModel(
                        id = 1,
                        postId = 1,
                        name = "abc",
                        email = "teste 2",
                        body = "Comentário recebido da API.",
                        isLocal = false
                    ),
                    CommentUiModel(
                        id = 2,
                        postId = 1,
                        name = "deb",
                        email = "teste",
                        body = "Outro comentário recebido da API.",
                        isLocal = false
                    )
                )
            ),
            onBackClick = {},
            onRetryClick = {},
            onAddComment = {}
        )
    }
}