package com.example.meditrackappv100.data

import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

private const val DATABASE_VERSION = 1
private const val DATABASE_NAME = "ControlMedicoDB.db"
private const val TABLE_NAME = "ControlMedico"

class DBHelper(context: Context) : SQLiteOpenHelper(
    context, DATABASE_NAME, null, DATABASE_VERSION
) {

    private val SQL_CREATE_ENTRIES =
        """
        CREATE TABLE $TABLE_NAME (
            ID INTEGER PRIMARY KEY AUTOINCREMENT,
            NOMBRES TEXT,
            EDAD INTEGER,
            PESO REAL,
            ALTURA REAL,
            PRESION TEXT,
            COMENTARIO TEXT,
            IMC REAL,
            FECHA_HORA TEXT
        );
        """.trimIndent()

    private val SQL_DELETE_ENTRIES = "DROP TABLE IF EXISTS $TABLE_NAME"

    override fun onCreate(db: SQLiteDatabase) {
        db.execSQL(SQL_CREATE_ENTRIES)
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL(SQL_DELETE_ENTRIES)
        onCreate(db)
    }

    override fun onDowngrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        onUpgrade(db, oldVersion, newVersion)
    }
}