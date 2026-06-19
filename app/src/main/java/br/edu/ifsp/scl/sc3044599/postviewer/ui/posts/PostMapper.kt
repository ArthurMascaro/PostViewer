package br.edu.ifsp.scl.sc3044599.postviewer.ui.posts

import br.edu.ifsp.scl.sc3044599.postviewer.data.remote.dto.PostDto
import br.edu.ifsp.scl.sc3044599.postviewer.ui.details.CommentUiModel

fun PostDto.toUiModel(comments: List<CommentUiModel>): PostUiModel {
    return PostUiModel(
        id = id,
        title = title,
        body = body,
        commentsCount = comments.size
    )
}

