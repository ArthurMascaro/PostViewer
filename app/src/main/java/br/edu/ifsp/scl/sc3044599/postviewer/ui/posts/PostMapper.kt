package br.edu.ifsp.scl.sc3044599.postviewer.ui.posts

import br.edu.ifsp.scl.sc3044599.postviewer.data.remote.dto.PostDto

fun PostDto.toUiModel(): PostUiModel {
    return PostUiModel(
        id = id,
        title = title,
        body = body
    )
}

