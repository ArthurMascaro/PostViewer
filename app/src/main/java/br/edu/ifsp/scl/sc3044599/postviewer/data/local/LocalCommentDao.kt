package br.edu.ifsp.scl.sc3044599.postviewer.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface LocalCommentDao {

    @Insert
    suspend fun insert(comment: LocalCommentEntity)

    @Query(
        """
        SELECT 
            * 
        FROM local_comments
        WHERE postId = :postId
        ORDER BY id ASC
        """
    )
    fun getComments(postId: Int): Flow<List<LocalCommentEntity>>

    @Query("""
        SELECT
            *
        FROM local_comments
        ORDER BY id ASC
    """)
    fun getAllComments(): Flow<List<LocalCommentEntity>>
}