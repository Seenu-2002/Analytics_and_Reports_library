package com.seenu.dev.android.analytics_reports_library

import android.content.Context
import android.database.Cursor
import android.util.Log
import androidx.room.InvalidationTracker
import androidx.room.Room
import androidx.room.RoomDatabase
import com.seenu.dev.android.analytics_reports_library.data.ColumnEntity
import com.seenu.dev.android.analytics_reports_library.data.TableEntity
import com.seenu.dev.android.analytics_reports_library.data.TableWithColumns
import com.seenu.dev.android.analytics_reports_library.data.TablesDatabase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

object Analytics {

    private val dispatcher = Dispatchers.IO

    private var _internalDb: TablesDatabase? = null

    suspend fun init(context: Context, database: RoomDatabase, tables: Array<String>) {
        withContext(dispatcher) {
            _internalDb = Room.databaseBuilder(
                context,
                TablesDatabase::class.java,
                "analytics_reports_database.db"
            ).build()

            val observer = object : InvalidationTracker.Observer(tables) {
                override fun onInvalidated(tables: Set<String>) {
                    Log.e("Analytics", "Tables invalidated: $tables")
                }
            }

            database.invalidationTracker.addObserver(observer)

            val tablesList = mutableListOf<TableWithColumns>()
            for (table in tables) {
                val cursor = database.query("PRAGMA table_info(`$table`)", null)
                Log.e("Analytics", "Analyzing table: $table")
                tablesList.add(cursor.parseTables(table))
                cursor.close()
            }
            Log.e("Analytics", "Inserting tables into internal database -> $tablesList")

            _internalDb?.dao?.insertTableWithColumns(tablesList)
        }
    }

    private fun Cursor.parseTables(tableName: String): TableWithColumns {
        val columns = mutableListOf<ColumnEntity>()

        val nameIndex = getColumnIndexOrThrow("name")
        val typeIndex = getColumnIndexOrThrow("type")

        while (moveToNext()) {
            val columnName = getString(nameIndex)
            val sqlType = getString(typeIndex) // ← REAL SQLite type

            columns.add(
                ColumnEntity(
                    name = columnName,
                    type = sqlType
                )
            )

            Log.e("Analytics", "Existing table: $tableName -> $columnName : $sqlType")
        }

        return TableWithColumns(
            table = TableEntity(name = tableName),
            columns = columns
        )
    }


}