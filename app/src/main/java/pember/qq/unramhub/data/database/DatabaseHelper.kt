package pember.qq.unramhub.data.database

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import pember.qq.unramhub.data.model.Report

// Versi database dinaikkan ke 2 karena ada perubahan skema (tambah kolom category)
class DatabaseHelper(context: Context) :
    SQLiteOpenHelper(context, "ReportDB", null, 2) {

    override fun onCreate(db: SQLiteDatabase) {
        db.execSQL("""
            CREATE TABLE reports (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                title TEXT,
                description TEXT,
                location TEXT,
                date TEXT,
                category TEXT
            )
        """.trimIndent())
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        // Jika versi lama kurang dari 2, tambahkan kolom category tanpa hapus data lama
        if (oldVersion < 2) {
            db.execSQL("ALTER TABLE reports ADD COLUMN category TEXT DEFAULT 'Lainnya'")
        }
    }

    // Update fungsi insert agar menerima kategori
    fun insertReport(title: String, desc: String, location: String, date: String, category: String): Boolean {
        val db = writableDatabase
        val values = ContentValues().apply {
            put("title", title)
            put("description", desc)
            put("location", location)
            put("date", date)
            put("category", category)
        }
        val result = db.insert("reports", null, values)
        db.close()
        return result > 0
    }

    fun getAllReports(): List<Report> {
        val list = mutableListOf<Report>()
        val db = readableDatabase
        val cursor = db.rawQuery("SELECT * FROM reports ORDER BY id DESC", null)

        if (cursor.moveToFirst()) {
            do {
                list.add(
                    Report(
                        id = cursor.getInt(cursor.getColumnIndexOrThrow("id")),
                        title = cursor.getString(cursor.getColumnIndexOrThrow("title")),
                        description = cursor.getString(cursor.getColumnIndexOrThrow("description")),
                        location = cursor.getString(cursor.getColumnIndexOrThrow("location")),
                        date = cursor.getString(cursor.getColumnIndexOrThrow("date")),
                        category = cursor.getString(cursor.getColumnIndexOrThrow("category"))
                    )
                )
            } while (cursor.moveToNext())
        }
        cursor.close()
        db.close()
        return list
    }
}