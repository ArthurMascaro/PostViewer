package br.edu.ifsp.scl.sc3044599.postviewer.ui.posts

import android.annotation.SuppressLint
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import br.edu.ifsp.scl.sc3044599.postviewer.ui.theme.PostViewerTheme

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PostsScreen(
    uiState: PostsUiState,
    onPostClick: (Int) -> Unit,
    onRetryClick: () -> Unit,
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
            PostsList(
                posts = uiState.posts,
                onPostClick = onPostClick,
                modifier = Modifier.padding(innerPadding)
            )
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
private fun PostsScreenPreview() {
    PostViewerTheme {
        PostsScreen(
            uiState = PostsUiState(
                isLoading = false,
                posts = listOf(
                    PostUiModel(
                        id = 1,
                        title = "Primeiro post",
                        body = "Conteúdo do primeiro post."
                    ),
                    PostUiModel(
                        id = 2,
                        title = "Segundo post",
                        body = "Conteúdo do segundo post."
                    )
                )
            ),
            onPostClick = {},
            onRetryClick = {}
        )
    }
}