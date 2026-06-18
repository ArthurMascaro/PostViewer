package br.edu.ifsp.scl.sc3044599.postviewer.ui.posts

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import br.edu.ifsp.scl.sc3044599.postviewer.ui.theme.PostViewerTheme

@Composable
fun PostItem(
    post: PostUiModel,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
){

}

@Preview(showBackground = true)
@Composable
private fun PostItemPreview() {
    PostViewerTheme {
        PostItem(
            post = PostUiModel(
                id = 1,
                title = "Preview",
                body = "Post Preview"
            ),
            onClick = {}
        )
    }
}