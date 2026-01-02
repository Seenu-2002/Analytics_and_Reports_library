package com.seenu.dev.android.analytics_reports_library.data

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(
    entities = [TableEntity::class, ColumnEntity::class],
    version = 1,
    exportSchema = false
)
abstract class TablesDatabase : RoomDatabase() {

    abstract val dao: TablesDao

}