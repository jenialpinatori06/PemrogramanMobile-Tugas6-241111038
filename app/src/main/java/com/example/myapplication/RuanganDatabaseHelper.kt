package com.example.myapplication

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class RuanganDatabaseHelper(context: Context) :
    SQLiteOpenHelper(context, DB_NAME, null, DB_VERSION) {

    companion object {
        private const val DB_NAME    = "sipinjam.db"
        private const val DB_VERSION = 1

        const val TABLE_RUANGAN     = "ruangan"
        const val COL_ID            = "id"
        const val COL_NAMA          = "nama"
        const val COL_KAPASITAS     = "kapasitas"
        const val COL_FASILITAS     = "fasilitas"
        const val COL_ICON          = "icon"
        const val COL_STATUS        = "status"        // "Tersedia" / "Dipinjam"
        const val COL_TANGGAL       = "tanggal"
        const val COL_WAKTU_MULAI   = "waktu_mulai"
        const val COL_WAKTU_SELESAI = "waktu_selesai"
        const val COL_KEPERLUAN     = "keperluan"
    }

    override fun onCreate(db: SQLiteDatabase) {
        val sql = """
            CREATE TABLE $TABLE_RUANGAN (
                $COL_ID            INTEGER PRIMARY KEY AUTOINCREMENT,
                $COL_NAMA          TEXT    NOT NULL,
                $COL_KAPASITAS     TEXT    NOT NULL,
                $COL_FASILITAS     TEXT    NOT NULL,
                $COL_ICON          TEXT    NOT NULL DEFAULT '🏫',
                $COL_STATUS        TEXT    NOT NULL DEFAULT 'Tersedia',
                $COL_TANGGAL       TEXT    NOT NULL DEFAULT '',
                $COL_WAKTU_MULAI   TEXT    NOT NULL DEFAULT '',
                $COL_WAKTU_SELESAI TEXT    NOT NULL DEFAULT '',
                $COL_KEPERLUAN     TEXT    NOT NULL DEFAULT ''
            )
        """.trimIndent()
        db.execSQL(sql)
        insertSampleData(db)
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS $TABLE_RUANGAN")
        onCreate(db)
    }

    private fun insertSampleData(db: SQLiteDatabase) {
        val samples = listOf(
            arrayOf("Ruang Kelas A101",  "40 orang", "AC • Proyektor • WiFi",          "🏫", "Tersedia", "", "", "", ""),
            arrayOf("Ruang Kelas B202",  "35 orang", "AC • Proyektor • Whiteboard",     "🏫", "Tersedia", "", "", "", ""),
            arrayOf("Lab Komputer 1",    "30 orang", "AC • 30 PC • WiFi • Proyektor",   "💻", "Dipinjam",
                    "28 Apr 2026", "08.00", "10.00", "Praktikum Pemrograman Mobile"),
            arrayOf("Aula Utama",        "200 orang","AC • Panggung • Sound System",    "🎭", "Tersedia", "", "", "", ""),
            arrayOf("Ruang Seminar",     "80 orang", "AC • Proyektor • Mic • Sound",    "🎤", "Tersedia", "", "", "", ""),
            arrayOf("Lab Komputer 2",    "25 orang", "AC • 25 PC • WiFi",               "💻", "Dipinjam",
                    "28 Apr 2026", "13.00", "15.00", "Kelas Algoritma"),
            arrayOf("Ruang Rapat Dosen", "20 orang", "AC • TV • Whiteboard",            "📊", "Tersedia", "", "", "", ""),
            arrayOf("Ruang Diskusi C301","15 orang", "AC • Whiteboard • WiFi",          "💬", "Tersedia", "", "", "", "")
        )
        samples.forEach { s ->
            val cv = ContentValues().apply {
                put(COL_NAMA,          s[0]); put(COL_KAPASITAS,     s[1])
                put(COL_FASILITAS,     s[2]); put(COL_ICON,          s[3])
                put(COL_STATUS,        s[4]); put(COL_TANGGAL,       s[5])
                put(COL_WAKTU_MULAI,   s[6]); put(COL_WAKTU_SELESAI, s[7])
                put(COL_KEPERLUAN,     s[8])
            }
            db.insert(TABLE_RUANGAN, null, cv)
        }
    }
}
