package br.edu.ifsp.scl.sc3044599.postviewer.ui

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.rememberNavController
import br.edu.ifsp.scl.sc3044599.postviewer.navigation.PostViewerNavHost

@Composable
fun PostViewerApp() {
    val navController = rememberNavController()

    PostViewerNavHost(
        navController = navController
    )
}

@Preview(showBackground = true)
@Composable
fun PostViewerAppPreview() {
    PostViewerApp()
}