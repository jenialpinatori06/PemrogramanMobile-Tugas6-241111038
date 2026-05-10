package com.example.myapplication

import android.content.ContentValues
import android.content.Context
import android.database.Cursor
import com.example.myapplication.RuanganDatabaseHelper as DBH

class RuanganRepository(context: Context) {

    private val db = DBH(context)

    // ── CREATE ────────────────────────────────────────────
    fun addRuangan(r: PeminjamanModel): Long {
        val cv = ContentValues().apply {
            put(DBH.COL_NAMA,          r.namaRuangan)
            put(DBH.COL_KAPASITAS,     r.kapasitas)
            put(DBH.COL_FASILITAS,     r.fasilitas)
            put(DBH.COL_ICON,          r.icon)
            put(DBH.COL_STATUS,        "Tersedia")
            put(DBH.COL_TANGGAL,       "")
            put(DBH.COL_WAKTU_MULAI,   "")
            put(DBH.COL_WAKTU_SELESAI, "")
            put(DBH.COL_KEPERLUAN,     "")
        }
        return db.writableDatabase.insert(DBH.TABLE_RUANGAN, null, cv)
    }

    // ── READ ──────────────────────────────────────────────
    fun getAllRuangan(): List<PeminjamanModel> {
        val list = mutableListOf<PeminjamanModel>()
        val cursor: Cursor = db.readableDatabase.query(
            DBH.TABLE_RUANGAN, null, null, null, null, null,
            "${DBH.COL_NAMA} ASC"
        )
        cursor.use {
            while (it.moveToNext()) list.add(it.toModel())
        }
        return list
    }

    fun getRuanganTersedia(): List<PeminjamanModel> {
        val list = mutableListOf<PeminjamanModel>()
        val cursor = db.readableDatabase.query(
            DBH.TABLE_RUANGAN, null,
            "${DBH.COL_STATUS} = ?", arrayOf("Tersedia"),
            null, null, "${DBH.COL_NAMA} ASC"
        )
        cursor.use { while (it.moveToNext()) list.add(it.toModel()) }
        return list
    }

    fun getRuanganById(id: Int): PeminjamanModel? {
        val cursor = db.readableDatabase.query(
            DBH.TABLE_RUANGAN, null,
            "${DBH.COL_ID} = ?", arrayOf(id.toString()),
            null, null, null
        )
        return cursor.use { if (it.moveToFirst()) it.toModel() else null }
    }

    fun countByStatus(status: String): Int {
        val cursor = db.readableDatabase.rawQuery(
            "SELECT COUNT(*) FROM ${DBH.TABLE_RUANGAN} WHERE ${DBH.COL_STATUS} = ?",
            arrayOf(status)
        )
        return cursor.use { if (it.moveToFirst()) it.getInt(0) else 0 }
    }

    // ── UPDATE ────────────────────────────────────────────
    fun updateRuangan(r: PeminjamanModel): Int {
        val cv = ContentValues().apply {
            put(DBH.COL_NAMA,      r.namaRuangan)
            put(DBH.COL_KAPASITAS, r.kapasitas)
            put(DBH.COL_FASILITAS, r.fasilitas)
            put(DBH.COL_ICON,      r.icon)
        }
        return db.writableDatabase.update(
            DBH.TABLE_RUANGAN, cv,
            "${DBH.COL_ID} = ?", arrayOf(r.id.toString())
        )
    }

    fun pinjamRuangan(id: Int, tanggal: String, mulai: String, selesai: String, keperluan: String): Int {
        val cv = ContentValues().apply {
            put(DBH.COL_STATUS,        "Dipinjam")
            put(DBH.COL_TANGGAL,       tanggal)
            put(DBH.COL_WAKTU_MULAI,   mulai)
            put(DBH.COL_WAKTU_SELESAI, selesai)
            put(DBH.COL_KEPERLUAN,     keperluan)
        }
        return db.writableDatabase.update(
            DBH.TABLE_RUANGAN, cv,
            "${DBH.COL_ID} = ?", arrayOf(id.toString())
        )
    }

    fun kembalikanRuangan(id: Int): Int {
        val cv = ContentValues().apply {
            put(DBH.COL_STATUS,        "Tersedia")
            put(DBH.COL_TANGGAL,       "")
            put(DBH.COL_WAKTU_MULAI,   "")
            put(DBH.COL_WAKTU_SELESAI, "")
            put(DBH.COL_KEPERLUAN,     "")
        }
        return db.writableDatabase.update(
            DBH.TABLE_RUANGAN, cv,
            "${DBH.COL_ID} = ?", arrayOf(id.toString())
        )
    }

    // ── DELETE ────────────────────────────────────────────
    fun deleteRuangan(id: Int): Int =
        db.writableDatabase.delete(
            DBH.TABLE_RUANGAN,
            "${DBH.COL_ID} = ?",
            arrayOf(id.toString())
        )

    // ── Helper extension ──────────────────────────────────
    private fun Cursor.toModel() = PeminjamanModel(
        id            = getInt(getColumnIndexOrThrow(DBH.COL_ID)),
        namaRuangan   = getString(getColumnIndexOrThrow(DBH.COL_NAMA)),
        kapasitas     = getString(getColumnIndexOrThrow(DBH.COL_KAPASITAS)),
        fasilitas     = getString(getColumnIndexOrThrow(DBH.COL_FASILITAS)),
        icon          = getString(getColumnIndexOrThrow(DBH.COL_ICON)),
        status        = getString(getColumnIndexOrThrow(DBH.COL_STATUS)),
        tanggal       = getString(getColumnIndexOrThrow(DBH.COL_TANGGAL)),
        waktuMulai    = getString(getColumnIndexOrThrow(DBH.COL_WAKTU_MULAI)),
        waktuSelesai  = getString(getColumnIndexOrThrow(DBH.COL_WAKTU_SELESAI)),
        keperluan     = getString(getColumnIndexOrThrow(DBH.COL_KEPERLUAN))
    )
}
