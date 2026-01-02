package com.seenu.dev.android.analytics_reports_library.data

import androidx.room.ColumnInfo
import androidx.room.Embedded
import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey
import androidx.room.Relation

@Entity(tableName = "table", indices = [Index(value = ["name"], unique = true)])
data class TableEntity constructor(
    @PrimaryKey(autoGenerate = true)
    val tableId: Long = 0L,
    val name: String
)

@Entity(
    tableName = "columns",
    foreignKeys = [
        ForeignKey(
            entity = TableEntity::class,
            parentColumns = ["tableId"],
            childColumns = ["tableOwnerId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [
        Index("tableOwnerId"),

    ]
)
data class ColumnEntity(
    @PrimaryKey(autoGenerate = true)
    val columnId: Long = 0L,
    val name: String,
    val type: String,
    val tableOwnerId: Long = 0L
)

data class TableWithColumns(
    @Embedded val table: TableEntity,
    @Relation(
        parentColumn = "tableId",
        entityColumn = "tableOwnerId"
    )
    val columns: List<ColumnEntity>
)
