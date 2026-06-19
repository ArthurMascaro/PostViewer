package br.edu.ifsp.scl.sc3044599.postviewer.ui.posts

data class PostsUiState(
    val isLoading: Boolean = true,
    val posts: List<PostUiModel> = emptyList(),
    val errorMessage: String? = null,
    var searchText: String = ""
)