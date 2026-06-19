package br.edu.ifsp.scl.sc3044599.postviewer.ui.posts

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import br.edu.ifsp.scl.sc3044599.postviewer.ui.theme.PostViewerTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PostsScreen(
    uiState: PostsUiState,
    onPostClick: (Int) -> Unit,
    onRetryClick: () -> Unit,
    onSearchChange: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    Scaffold(
        modifier = modifier,
        topBar = {
            TopAppBar(
                title = {
                    Text(text = "Posts")
                },

            )
        }
    ) {
        innerPadding ->
            PostsContent(
                uiState = uiState,
                onPostClick = onPostClick,
                onRetryClick = onRetryClick,
                onSearchChange = onSearchChange,
                modifier = Modifier.padding(innerPadding)
            )
    }
}

@Composable
private fun PostsContent(
    uiState: PostsUiState,
    onPostClick: (Int) -> Unit,
    onRetryClick: () -> Unit,
    onSearchChange: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    when {
        uiState.isLoading -> {
            LoadingContent(modifier)
        }

        uiState.errorMessage != null -> {
            ErrorContent(
                message = uiState.errorMessage,
                onRetryClick,
                modifier
            )
        }

        else -> {
            Column(
                modifier = modifier.fillMaxSize()
            ) {
                OutlinedTextField(
                    value = uiState.searchText,
                    onValueChange = onSearchChange,
                    label = {
                        Text(text = "Buscar por título")
                    },
                    singleLine = true,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp)
                )

                if (uiState.posts.isEmpty()) {
                    EmptyContent(
                        modifier = Modifier.weight(1f),
                    )
                } else {
                    PostsList(
                        posts = uiState.posts,
                        onPostClick = onPostClick,
                        modifier = Modifier.weight(1f)
                    )
                }
            }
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
private fun ErrorContent (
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
        Text(text = "Nenhum post encontrado")
    }
}

@Composable
private fun PostsList(
    posts: List<PostUiModel>,
    onPostClick: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        modifier = modifier.fillMaxSize()
    ) {
        items(
            items = posts,
            key = { post -> post.id }
        ) { post ->
            PostItem(
                post = post,
                onClick = {
                    onPostClick(post.id)
                }
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun PostsLoadingPreview() {
    PostViewerTheme {
        PostsScreen(
            uiState = PostsUiState(isLoading = true),
            onPostClick = {},
            onRetryClick = {},
            onSearchChange = {}
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun PostsEmptyPreview() {
    PostViewerTheme {
        PostsScreen(
            uiState = PostsUiState(
                isLoading = false,
                posts = emptyList()
            ),
            onPostClick = {},
            onRetryClick = {},
            onSearchChange = {}
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun PostsErrorPreview() {
    PostViewerTheme {
        PostsScreen(
            uiState = PostsUiState(
                isLoading = false,
                errorMessage = "Erro ao carregar Posts"
            ),
            onPostClick = {},
            onRetryClick = {},
            onSearchChange = {}
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun PostsScreenPreview() {
    PostViewerTheme {
        PostsScreen(
            uiState = PostsUiState(
                isLoading = false,
                posts = listOf(
                    PostUiModel(
                        id = 1,
                        title = "Primeiro post",
                        body = "Conteúdo do primeiro post.",
                        commentsCount = 5
                    ),
                    PostUiModel(
                        id = 2,
                        title = "Segundo post",
                        body = "Conteúdo do segundo post.",
                        commentsCount = 7
                    )
                )
            ),
            onPostClick = {},
            onRetryClick = {},
            onSearchChange = {}
        )
    }
}
