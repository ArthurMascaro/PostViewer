package br.edu.ifsp.scl.sc3044599.postviewer.data.repository

import br.edu.ifsp.scl.sc3044599.postviewer.data.remote.PostApi
import br.edu.ifsp.scl.sc3044599.postviewer.data.remote.dto.CommentDto
import br.edu.ifsp.scl.sc3044599.postviewer.data.remote.dto.PostDto

class PostRepository(
    private val postApi: PostApi
) {

    suspend fun getPosts(): List<PostDto> {
        return postApi.getPosts()
    }

    suspend fun getComments(postId: Int): List<CommentDto> {
        return postApi.getComments(postId)
    }

    suspend fun getAllComments(): List<CommentDto>{
        return postApi.getComments()
    }
}