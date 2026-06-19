package br.edu.ifsp.scl.sc3044599.postviewer.ui.details

data class PostDetailsUiState(
    val isLoading: Boolean = true,
    val comments: List<CommentUiModel> = emptyList(),
    val errorMessage: String? = null
)