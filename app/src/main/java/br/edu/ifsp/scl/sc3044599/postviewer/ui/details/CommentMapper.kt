package br.edu.ifsp.scl.sc3044599.postviewer.ui.details

import br.edu.ifsp.scl.sc3044599.postviewer.data.local.LocalCommentEntity
import br.edu.ifsp.scl.sc3044599.postviewer.data.remote.dto.CommentDto

fun CommentDto.toUiModel(): CommentUiModel {
    return CommentUiModel(
        id = id,
        postId = postId,
        name = name,
        email = email,
        body = body,
        isLocal = false
    )
}

fun LocalCommentEntity.toUiModel(): CommentUiModel {
    return CommentUiModel(
        id = id,
        postId = postId,
        name = "Você",
        email = null,
        body = body,
        isLocal = true
    )
}