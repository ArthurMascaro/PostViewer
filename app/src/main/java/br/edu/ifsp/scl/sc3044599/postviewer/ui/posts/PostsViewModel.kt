package br.edu.ifsp.scl.sc3044599.postviewer.ui.posts

import android.app.Application
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import br.edu.ifsp.scl.sc3044599.postviewer.PostViewerApplication
import br.edu.ifsp.scl.sc3044599.postviewer.data.remote.RetrofitProvider
import br.edu.ifsp.scl.sc3044599.postviewer.data.repository.PostRepository
import br.edu.ifsp.scl.sc3044599.postviewer.ui.details.CommentUiModel
import br.edu.ifsp.scl.sc3044599.postviewer.ui.details.PostDetailsUiState
import br.edu.ifsp.scl.sc3044599.postviewer.ui.details.toUiModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.launch

class PostsViewModel(
    private val repository: PostRepository = PostRepository(RetrofitProvider.postApi)

): ViewModel() {
    private val state = MutableStateFlow(PostsUiState())

    val uiState: StateFlow<PostsUiState> = state

    private var allPosts = emptyList<PostUiModel>()

    private var allComments = emptyList<CommentUiModel>()

    init {
        loadPosts()
    }

    fun loadPosts() {
        viewModelScope.launch {
            state.value = PostsUiState(
                isLoading = true
            )

            try {
                allComments = repository.getAllComments().map { it.toUiModel() };

                allPosts = repository
                    .getPosts()
                    .map { it.toUiModel(allComments.filter { comment -> comment.postId.equals(it.id)}) }

                state.value = PostsUiState(
                    isLoading = false,
                    posts = filterPosts(state.value.searchText)
                )
            } catch (error: Exception){
                state.value = PostsUiState(
                    isLoading = false,
                    errorMessage = "Não foi possível carregar os posts"
                )
            }
        }
    }

    fun searchPosts(text: String){
        state.value = state.value.copy(
            searchText = text,
            posts = filterPosts(text)
        )
    }

    private fun filterPosts(text: String?): List<PostUiModel>{
        if (text.isNullOrBlank()) {
            return allPosts
        }

        return allPosts.filter { post ->
            text.let { post.title.contains(it, ignoreCase = true) }
        }

    }

}