package br.edu.ifsp.scl.sc3044599.postviewer.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import br.edu.ifsp.scl.sc3044599.postviewer.ui.details.PostDetailsRoute
import br.edu.ifsp.scl.sc3044599.postviewer.ui.posts.PostsRoute
import java.util.Map.entry

private const val POSTS_ROUTE = "posts"
private const val POST_ID = "postId"
private const val POST_DETAILS_ROUTE = "post/{$POST_ID}"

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
                onPostClick = { postId ->
                    navController.navigate("post/$postId")
                }
            )
        }

        composable(
            route = POST_DETAILS_ROUTE,
            arguments = listOf(
                navArgument(POST_ID) {
                    type = NavType.IntType
                }
            )
        ) { entry ->
            val postId = entry.arguments?.getInt(POST_ID)

            if (postId != null) {
                PostDetailsRoute(
                    postId = postId,
                    onBackClick = {
                        navController.popBackStack()
                    }
                )
            }
        }
    }
}