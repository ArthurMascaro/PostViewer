package br.edu.ifsp.scl.sc3044599.postviewer.ui.details

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import br.edu.ifsp.scl.sc3044599.postviewer.ui.theme.PostViewerTheme

@Composable
fun CommentItem(
    comment: CommentUiModel,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = comment.name,
                style = MaterialTheme.typography.titleMedium
            )

            if (comment.email != null) {
                Text(
                    text = comment.email,
                    style = MaterialTheme.typography.labelMedium,
                    modifier = Modifier.padding(top = 4.dp)
                )
            }

            Text(
                text = comment.body,
                style = MaterialTheme.typography.bodyMedium,
                modifier = Modifier.padding(top = 12.dp)
            )

            if (comment.isLocal) {
                Text(
                    text = "Comentário local",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.padding(top = 8.dp)
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun RemoteCommentItemPreview() {
    PostViewerTheme {
        CommentItem(
            comment = CommentUiModel(
                id = 1,
                postId = 1,
                name = "Arthur Mascaro",
                email = "arthur.mascaro@gmail.com",
                body = "Comentário de API",
                isLocal = false
            ),
            modifier = Modifier.padding(16.dp)
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun LocalCommentItemPreview() {
    PostViewerTheme {
        CommentItem(
            comment = CommentUiModel(
                id = 1,
                postId = 1,
                name = "ArthurMascaro",
                email = null,
                body = "Comentário Local",
                isLocal = true
            ),
            modifier = Modifier.padding(16.dp)
        )
    }
}