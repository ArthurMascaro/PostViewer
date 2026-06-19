package br.edu.ifsp.scl.sc3044599.postviewer

import android.app.Application
import androidx.room.Room
import br.edu.ifsp.scl.sc3044599.postviewer.data.local.PostViewerDatabase

class PostViewerApplication : Application() {

    val database: PostViewerDatabase by lazy {
        Room.databaseBuilder(
            applicationContext,
            PostViewerDatabase::class.java,
            "postviewer_database"
        ).build()
    }
}