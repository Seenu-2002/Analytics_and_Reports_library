package com.seenu.dev.android.analytics_reports_library.data

import androidx.room.Dao
import androidx.room.Transaction
import androidx.room.Upsert

@Dao
interface TablesDao {

    @Transaction
    suspend fun insertTableWithColumns(tableWithColumns: List<TableWithColumns>) {
        for (table in tableWithColumns) {
            insertTableWithColumns(table)
        }
    }

    @Transaction
    suspend fun insertTableWithColumns(tableWithColumns: TableWithColumns) {
        val table = tableWithColumns.table
        val tableId = upsertTable(table)

        if (tableId == -1L) {
            // FIXME: Validate this case
            return
        }

        for (column in tableWithColumns.columns) {
            val columnWithTableId = column.copy(tableOwnerId = tableId)
            insertColumn(columnWithTableId)
        }
    }

    @Upsert
    suspend fun upsertTable(table: TableEntity): Long

    @Upsert
    suspend fun insertColumn(column: ColumnEntity): Long

}