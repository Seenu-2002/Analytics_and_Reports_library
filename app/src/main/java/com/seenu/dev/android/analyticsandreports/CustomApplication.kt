package com.seenu.dev.android.analyticsandreports

import android.app.Application
import androidx.room.Room
import androidx.room.RoomDatabase
import com.seenu.dev.android.analytics_reports_library.Analytics
import com.seenu.dev.android.analyticsandreports.room.NotesDatabase
import kotlinx.coroutines.DelicateCoroutinesApi
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class CustomApplication : Application() {

    companion object {
        private var _db: NotesDatabase? = null

        fun getDatabase(): NotesDatabase {
            return _db!!
        }
    }

    @OptIn(DelicateCoroutinesApi::class)
    override fun onCreate() {
        super.onCreate()
        _db = Room.databaseBuilder(
            applicationContext,
            NotesDatabase::class.java,
            "notes_database.db"
        ).build()

        GlobalScope.launch {
            Analytics.init(this@CustomApplication, _db!!, arrayOf("note"))
        }
    }

}