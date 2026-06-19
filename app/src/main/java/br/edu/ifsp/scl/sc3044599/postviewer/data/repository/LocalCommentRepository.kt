package br.edu.ifsp.scl.sc3044599.postviewer.data.repository

import br.edu.ifsp.scl.sc3044599.postviewer.data.local.LocalCommentDao
import br.edu.ifsp.scl.sc3044599.postviewer.data.local.LocalCommentEntity
import kotlinx.coroutines.flow.Flow

class LocalCommentRepository(
    private val dao: LocalCommentDao
) {

    fun getComments(postId: Int): Flow<List<LocalCommentEntity>> {
        return dao.getComments(postId)
    }

    fun getAllComments(): Flow<List<LocalCommentEntity>>{
        return dao.getAllComments()
    }

    suspend fun addComment(
        postId: Int,
        body: String
    ) {
        val comment = LocalCommentEntity(
            postId = postId,
            body = body
        )

        dao.insert(comment)
    }
}