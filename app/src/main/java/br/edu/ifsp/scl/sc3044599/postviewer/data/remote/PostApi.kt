package br.edu.ifsp.scl.sc3044599.postviewer.data.remote

import br.edu.ifsp.scl.sc3044599.postviewer.data.remote.dto.CommentDto
import br.edu.ifsp.scl.sc3044599.postviewer.data.remote.dto.PostDto
import retrofit2.http.GET
import retrofit2.http.Path

interface PostApi {

    @GET("posts")
    suspend fun getPosts(): List<PostDto>

    @GET("comments")
    suspend fun getComments(): List<CommentDto>

    @GET("posts/{postId}/comments")
    suspend fun getComments(
        @Path("postId") postId: Int
    ): List<CommentDto>
}