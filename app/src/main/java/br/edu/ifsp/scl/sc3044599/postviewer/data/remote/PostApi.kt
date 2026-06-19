package br.edu.ifsp.scl.sc3044599.postviewer.data.remote

import br.edu.ifsp.scl.sc3044599.postviewer.data.remote.dto.PostDto
import retrofit2.http.GET

interface PostApi {

    @GET("posts")
    suspend fun getPosts(): List<PostDto>
}