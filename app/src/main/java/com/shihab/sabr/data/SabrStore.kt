package com.shihab.sabr.data

import android.content.Context
import android.content.SharedPreferences
import com.shihab.sabr.model.AppLang
import com.shihab.sabr.model.SabrCatalog
import com.shihab.sabr.model.StreakRun
import com.shihab.sabr.model.ThemeMode
import org.json.JSONArray
import org.json.JSONObject

class SabrStore(context: Context) {
    private val prefs: SharedPreferences =
        context.applicationContext.getSharedPreferences("sabr_prefs", Context.MODE_PRIVATE)

    fun loadStartedAt(): Long {
        val saved = prefs.getLong(KEY_STARTED_AT, -1L)
        if (saved > 0L) return saved
        val now = System.currentTimeMillis()
        saveStartedAt(now)
        return now
    }

    fun saveStartedAt(timestampMs: Long) {
        prefs.edit().putLong(KEY_STARTED_AT, timestampMs).apply()
    }

    fun loadRuns(): List<StreakRun> {
        val raw = prefs.getString(KEY_RUNS, null) ?: return emptyList()
        return try {
            val arr = JSONArray(raw)
            buildList {
                for (i in 0 until arr.length()) {
                    val obj = arr.getJSONObject(i)
                    add(
                        StreakRun(
                            days = obj.optInt("days", 0),
                            rankIndex = obj.optInt("rankIndex", 0),
                            startedAt = obj.optLong("startedAt", 0L),
                            endedAt = obj.optLong("endedAt", 0L),
                            reason = obj.optString("reason", "")
                        )
                    )
                }
            }
        } catch (_: Exception) {
            emptyList()
        }
    }

    fun saveRuns(runs: List<StreakRun>) {
        val capped = runs.take(SabrCatalog.MAX_RUNS)
        val arr = JSONArray()
        for (run in capped) {
            val obj = JSONObject().apply {
                put("days", run.days)
                put("rankIndex", run.rankIndex)
                put("startedAt", run.startedAt)
                put("endedAt", run.endedAt)
                put("reason", run.reason)
            }
            arr.put(obj)
        }
        prefs.edit().putString(KEY_RUNS, arr.toString()).apply()
    }

    fun clearRuns() {
        prefs.edit().remove(KEY_RUNS).apply()
    }

    fun loadLang(): AppLang = AppLang.fromCode(prefs.getString(KEY_LANG, "bn"))

    fun saveLang(lang: AppLang) {
        prefs.edit().putString(KEY_LANG, lang.code).apply()
    }

    fun loadTheme(): ThemeMode = ThemeMode.fromCode(prefs.getString(KEY_THEME, "system"))

    fun saveTheme(mode: ThemeMode) {
        prefs.edit().putString(KEY_THEME, mode.code).apply()
    }

    companion object {
        private const val KEY_STARTED_AT = "sthir:startedAt"
        private const val KEY_RUNS = "sthir:runs"
        private const val KEY_LANG = "sthir:lang"
        private const val KEY_THEME = "sthir:theme"
    }
}
