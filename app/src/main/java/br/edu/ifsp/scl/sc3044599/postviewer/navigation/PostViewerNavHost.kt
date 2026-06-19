package br.edu.ifsp.scl.sc3044599.postviewer.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import br.edu.ifsp.scl.sc3044599.postviewer.ui.posts.PostsRoute

private const val POSTS_ROUTE = "posts"

@Composable
fun PostViewerNavHost(
    navController: NavHostController,
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = navController,
        startDestination = POSTS_ROUTE,
        modifier = modifier
    ) {
        composable(route = POSTS_ROUTE) {
            PostsRoute(
                onPostClick = {} // aguardando rota de detalhes :) Oi pedrão, testando se você vê todos os commit mesmo hahahaha
            )
        }
    }
}