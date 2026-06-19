package br.edu.ifsp.scl.sc3044599.postviewer.ui.posts

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import br.edu.ifsp.scl.sc3044599.postviewer.ui.theme.PostViewerTheme

@Composable
fun PostItem(
    post: PostUiModel,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
){
    Card(
        onClick = onClick,
        modifier = modifier.fillMaxWidth()
    ) {
        Row(
        ) {
            Column(
                modifier = Modifier.padding(16.dp)
            ) {
                Row(){
                    Text(
                        text = post.commentsCount.toString(),
                        style = MaterialTheme.typography.labelSmall,
                        color = Color.Red,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.padding(top = 2.dp, end = 5.dp)
                    )
                    Text(
                        text = post.title,
                        style = MaterialTheme.typography.titleMedium,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )
                }


                Text(
                    text = post.body,
                    style = MaterialTheme.typography.bodyMedium,
                    maxLines = 3,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.padding(top = 8.dp)
                )
            }
        }

    }
}

@Preview(showBackground = true)
@Composable
private fun PostItemPreview() {
    PostViewerTheme {
        PostItem(
            post = PostUiModel(
                id = 1,
                title = "Preview",
                body = "Post Preview",
                commentsCount = 10
            ),
            onClick = {}
        )
    }
}