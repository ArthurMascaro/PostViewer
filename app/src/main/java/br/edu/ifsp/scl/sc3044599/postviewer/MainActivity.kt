package br.edu.ifsp.scl.sc3044599.postviewer

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import br.edu.ifsp.scl.sc3044599.postviewer.ui.PostViewerApp
import br.edu.ifsp.scl.sc3044599.postviewer.ui.theme.PostViewerTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContent {
            PostViewerTheme {
                PostViewerApp()
            }
        }
    }
}
