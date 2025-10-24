package com.example.meditrackappv100.data

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.widget.Toast
import com.example.meditrackappv100.entity.ControlMedico

class ControlMedicoDAO(private val context: Context) {

    private val dbHelper: DBHelper = DBHelper(context)
    private val TABLE_NAME = "ControlMedico"

    fun insertarControl(control: ControlMedico): Long {
        val db: SQLiteDatabase = dbHelper.writableDatabase
        val values = ContentValues().apply {
            put("NOMBRES", control.nombres)
            put("EDAD", control.edad)
            put("PESO", control.peso)
            put("ALTURA", control.altura)
            put("PRESION", control.presionArterial)
            put("COMENTARIO", control.comentario)
            put("IMC", control.imc)
            put("FECHA_HORA", control.fechaHora)
        }

        val newRowId = db.insert(TABLE_NAME, null, values)
        db.close()
        return newRowId
    }

    fun obtenerTodosLosControles(): List<ControlMedico> {
        val controlesList = mutableListOf<ControlMedico>()
        val db: SQLiteDatabase = dbHelper.readableDatabase
        val cursor = db.rawQuery("SELECT * FROM $TABLE_NAME ORDER BY ID DESC", null)

        try {
            while (cursor.moveToNext()) {
                val control = ControlMedico(
                    id = cursor.getInt(cursor.getColumnIndexOrThrow("ID")),
                    nombres = cursor.getString(cursor.getColumnIndexOrThrow("NOMBRES")),
                    edad = cursor.getInt(cursor.getColumnIndexOrThrow("EDAD")),
                    peso = cursor.getDouble(cursor.getColumnIndexOrThrow("PESO")),
                    altura = cursor.getDouble(cursor.getColumnIndexOrThrow("ALTURA")),
                    presionArterial = cursor.getString(cursor.getColumnIndexOrThrow("PRESION")),
                    comentario = cursor.getString(cursor.getColumnIndexOrThrow("COMENTARIO")),
                    imc = cursor.getDouble(cursor.getColumnIndexOrThrow("IMC")),
                    fechaHora = cursor.getString(cursor.getColumnIndexOrThrow("FECHA_HORA"))
                )
                controlesList.add(control)
            }
        } catch (e: Exception) {
            Toast.makeText(context, "Error al leer la BD: ${e.message}", Toast.LENGTH_LONG).show()
        } finally {
            cursor.close()
            db.close()
        }
        return controlesList
    }

    fun obtenerControlPorId(id: Int): ControlMedico? {
        val db: SQLiteDatabase = dbHelper.readableDatabase
        var control: ControlMedico? = null
        val selection = "ID = ?"
        val selectionArgs = arrayOf(id.toString())

        val cursor = db.query(TABLE_NAME, null, selection, selectionArgs, null, null, null)

        try {
            if (cursor.moveToFirst()) {
                control = ControlMedico(
                    id = cursor.getInt(cursor.getColumnIndexOrThrow("ID")),
                    nombres = cursor.getString(cursor.getColumnIndexOrThrow("NOMBRES")),
                    edad = cursor.getInt(cursor.getColumnIndexOrThrow("EDAD")),
                    peso = cursor.getDouble(cursor.getColumnIndexOrThrow("PESO")),
                    altura = cursor.getDouble(cursor.getColumnIndexOrThrow("ALTURA")),
                    presionArterial = cursor.getString(cursor.getColumnIndexOrThrow("PRESION")),
                    comentario = cursor.getString(cursor.getColumnIndexOrThrow("COMENTARIO")),
                    imc = cursor.getDouble(cursor.getColumnIndexOrThrow("IMC")),
                    fechaHora = cursor.getString(cursor.getColumnIndexOrThrow("FECHA_HORA"))
                )
            }
        } catch (e: Exception) {
            e.printStackTrace()
        } finally {
            cursor.close()
            db.close()
        }
        return control
    }

    fun eliminarControl(id: Int): Int {
        val db: SQLiteDatabase = dbHelper.writableDatabase
        val selection = "ID = ?"
        val selectionArgs = arrayOf(id.toString())

        val deletedRows = db.delete(TABLE_NAME, selection, selectionArgs)
        db.close()
        return deletedRows
    }
}