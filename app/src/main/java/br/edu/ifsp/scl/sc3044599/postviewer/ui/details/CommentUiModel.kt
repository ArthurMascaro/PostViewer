package br.edu.ifsp.scl.sc3044599.postviewer.ui.details

data class CommentUiModel(
    val id: Int,
    val postId: Int,
    val name: String,
    val email: String?,
    val body: String,
    val isLocal: Boolean
)