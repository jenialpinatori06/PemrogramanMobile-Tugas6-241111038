package com.example.myapplication

import android.content.Context
import android.content.SharedPreferences

class SessionManager(context: Context) {

    private val prefs: SharedPreferences =
        context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)

    companion object {
        private const val PREF_NAME  = "SiPinjamSession"
        private const val KEY_LOGIN  = "isLogin"
        private const val KEY_USER   = "username"
        private const val KEY_EMAIL  = "email"
        private const val KEY_PRODI  = "prodi"
        private const val KEY_NIM    = "nim"
    }

    fun saveLoginSession(username: String, nim: String = "", prodi: String = "Sistem Informasi") {
        val email = "${username.lowercase()}@widyatama.ac.id"
        prefs.edit().apply {
            putBoolean(KEY_LOGIN, true)
            putString(KEY_USER,  username)
            putString(KEY_EMAIL, email)
            putString(KEY_NIM,   nim)
            putString(KEY_PRODI, prodi)
            apply()
        }
    }

    fun isLoggedIn(): Boolean = prefs.getBoolean(KEY_LOGIN, false)
    fun getUsername(): String  = prefs.getString(KEY_USER,  "Pengguna") ?: "Pengguna"
    fun getEmail(): String     = prefs.getString(KEY_EMAIL, "-") ?: "-"
    fun getProdi(): String     = prefs.getString(KEY_PRODI, "Sistem Informasi") ?: "Sistem Informasi"
    fun getNim(): String       = prefs.getString(KEY_NIM,   "-") ?: "-"

    fun clearSession() {
        prefs.edit().clear().apply()
    }
}
