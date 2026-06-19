package br.edu.ifsp.scl.sc3044599.postviewer.ui.posts

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import br.edu.ifsp.scl.sc3044599.postviewer.data.remote.RetrofitProvider
import br.edu.ifsp.scl.sc3044599.postviewer.data.repository.PostRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class PostsViewModel(
    private val repository: PostRepository = PostRepository(RetrofitProvider.postApi)
): ViewModel() {
    private val state = MutableStateFlow(PostsUiState())

    val uiState: StateFlow<PostsUiState> = state

    init {
        loadPosts()
    }

    fun loadPosts() {
        viewModelScope.launch {
            state.value = PostsUiState(
                isLoading = true
            )

            try {
                val posts = repository
                    .getPosts()
                    .map { it.toUiModel() }

                state.value = PostsUiState(
                    isLoading = false,
                    posts
                )
            } catch (error: Exception){
                state.value = PostsUiState(
                    isLoading = false,
                    errorMessage = "Não foi possível carregar os posts"
                )
            }
        }
    }

}