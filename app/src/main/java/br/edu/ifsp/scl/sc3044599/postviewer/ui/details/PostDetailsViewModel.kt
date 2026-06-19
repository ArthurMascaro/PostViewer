package br.edu.ifsp.scl.sc3044599.postviewer.ui.details

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import br.edu.ifsp.scl.sc3044599.postviewer.PostViewerApplication
import br.edu.ifsp.scl.sc3044599.postviewer.data.remote.RetrofitProvider
import br.edu.ifsp.scl.sc3044599.postviewer.data.repository.PostRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class PostDetailsViewModel(
    application: Application
) : AndroidViewModel(application) {

    private val postRepository =
        PostRepository(RetrofitProvider.postApi)

    private val localRepository =
        (application as PostViewerApplication).localCommentRepository

    private val state = MutableStateFlow(PostDetailsUiState())

    val uiState: StateFlow<PostDetailsUiState> = state

    fun loadComments(postId: Int) {
        viewModelScope.launch {
            state.value = PostDetailsUiState(
                isLoading = true
            )

            try {
                val remoteComments = postRepository
                    .getComments(postId)
                    .map { it.toUiModel() }

                localRepository
                    .getComments(postId)
                    .collect { localEntities ->
                        val localComments = localEntities
                            .map { it.toUiModel() }

                        state.value = PostDetailsUiState(
                            isLoading = false,
                            comments = remoteComments + localComments
                        )
                    }
            } catch (error: Exception) {
                state.value = PostDetailsUiState(
                    isLoading = false,
                    errorMessage = "Não foi possível carregar os comentários."
                )
            }
        }
    }

    fun addComment(
        postId: Int,
        body: String
    ) {
        if (body.isBlank()) {
            return
        }

        viewModelScope.launch {
            localRepository.addComment(
                postId = postId,
                body = body.trim()
            )
        }
    }
}