package br.edu.ifsp.scl.sc3044599.postviewer.ui.details

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import br.edu.ifsp.scl.sc3044599.postviewer.data.remote.RetrofitProvider
import br.edu.ifsp.scl.sc3044599.postviewer.data.repository.PostRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class PostDetailsViewModel(
    private val repository: PostRepository =
        PostRepository(RetrofitProvider.postApi)
) : ViewModel() {

    private val state = MutableStateFlow(PostDetailsUiState())

    val uiState: StateFlow<PostDetailsUiState> = state

    fun loadComments(postId: Int) {
        viewModelScope.launch {
            state.value = PostDetailsUiState(
                isLoading = true
            )

            try {
                val comments = repository
                    .getComments(postId)
                    .map { it.toUiModel() }

                state.value = PostDetailsUiState(
                    isLoading = false,
                    comments = comments
                )
            } catch (error: Exception) {
                state.value = PostDetailsUiState(
                    isLoading = false,
                    errorMessage = "Não foi possível carregar os comentários"
                )
            }
        }
    }
}