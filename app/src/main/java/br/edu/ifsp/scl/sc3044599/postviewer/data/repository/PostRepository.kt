package br.edu.ifsp.scl.sc3044599.postviewer.data.repository

import br.edu.ifsp.scl.sc3044599.postviewer.data.remote.PostApi
import br.edu.ifsp.scl.sc3044599.postviewer.data.remote.dto.PostDto

class PostRepository(
    private val postApi: PostApi
) {

    suspend fun getPosts(): List<PostDto> {
        return postApi.getPosts()
    }
}