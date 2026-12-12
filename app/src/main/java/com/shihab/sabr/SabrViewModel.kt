package com.shihab.sabr

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.shihab.sabr.data.SabrStore
import com.shihab.sabr.model.AppLang
import com.shihab.sabr.model.AppTab
import com.shihab.sabr.model.DailyQuote
import com.shihab.sabr.model.HistoryFilter
import com.shihab.sabr.model.RankInfo
import com.shihab.sabr.model.SabrCatalog
import com.shihab.sabr.model.StreakRun
import com.shihab.sabr.model.ThemeMode
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.time.LocalDate

data class SabrUiState(
    val currentTab: AppTab = AppTab.HOME,
    val startedAt: Long = System.currentTimeMillis(),
    val nowMs: Long = System.currentTimeMillis(),
    val runs: List<StreakRun> = emptyList(),
    val historyFilter: HistoryFilter = HistoryFilter.ALL,
    val lang: AppLang = AppLang.BN,
    val themeMode: ThemeMode = ThemeMode.SYSTEM,
    val privacyBlur: Boolean = false,
    val isSosOpen: Boolean = false,
    val showFreshStartBanner: Boolean = false
) {
    val elapsedMs: Long
        get() = (nowMs - startedAt).coerceAtLeast(0L)

    val totalSeconds: Long
        get() = elapsedMs / 1000L

    val days: Int
        get() = (totalSeconds / 86_400L).toInt()

    val hours: Int
        get() = ((totalSeconds % 86_400L) / 3_600L).toInt()

    val minutes: Int
        get() = ((totalSeconds % 3_600L) / 60L).toInt()

    val seconds: Int
        get() = (totalSeconds % 60L).toInt()

    val currentRankIndex: Int
        get() = SabrCatalog.rankIndexForDays(days)

    val currentRank: RankInfo
        get() = SabrCatalog.RANKS[currentRankIndex]

    val nextRank: RankInfo?
        get() = SabrCatalog.RANKS.getOrNull(currentRankIndex + 1)

    val daysToNextRank: Int
        get() = nextRank?.let { (it.days - days).coerceAtLeast(0) } ?: 0

    val rankProgress: Float
        get() {
            val next = nextRank ?: return 1f
            val span = (next.days - currentRank.days).coerceAtLeast(1)
            val currentSpanMs = elapsedMs - currentRank.days * SabrCatalog.DAY_MS
            return (currentSpanMs.toFloat() / (span * SabrCatalog.DAY_MS).toFloat()).coerceIn(0f, 1f)
        }

    val dailyQuote: DailyQuote
        get() {
            val dayIndex = (LocalDate.now().toEpochDay() % SabrCatalog.QUOTES.size).toInt()
            return SabrCatalog.QUOTES[dayIndex.coerceIn(0, SabrCatalog.QUOTES.lastIndex)]
        }

    val longestStreakDays: Int
        get() = maxOf(days, runs.maxOfOrNull { it.days } ?: 0)
}

class SabrViewModel(application: Application) : AndroidViewModel(application) {
    private val store = SabrStore(application)

    private val _uiState = MutableStateFlow(
        SabrUiState(
            startedAt = store.loadStartedAt(),
            nowMs = System.currentTimeMillis(),
            runs = store.loadRuns(),
            lang = store.loadLang(),
            themeMode = store.loadTheme()
        )
    )
    val uiState: StateFlow<SabrUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            while (true) {
                delay(1000L)
                _uiState.update { it.copy(nowMs = System.currentTimeMillis()) }
            }
        }
    }

    fun selectTab(tab: AppTab) {
        _uiState.update { it.copy(currentTab = tab) }
    }

    fun togglePrivacyBlur() {
        _uiState.update { it.copy(privacyBlur = !it.privacyBlur) }
    }

    fun openSos() {
        _uiState.update { it.copy(isSosOpen = true) }
    }

    fun closeSos() {
        _uiState.update { it.copy(isSosOpen = false) }
    }

    fun setLang(lang: AppLang) {
        store.saveLang(lang)
        _uiState.update { it.copy(lang = lang) }
    }

    fun setThemeMode(mode: ThemeMode) {
        store.saveTheme(mode)
        _uiState.update { it.copy(themeMode = mode) }
    }

    fun setHistoryFilter(filter: HistoryFilter) {
        _uiState.update { it.copy(historyFilter = filter) }
    }

    fun resetStreak(reason: String) {
        val now = System.currentTimeMillis()
        val state = _uiState.value
        val trimmedReason = reason.trim().take(SabrCatalog.MAX_REASON_LENGTH)
        val archived = StreakRun(
            days = state.days,
            rankIndex = state.currentRankIndex,
            startedAt = state.startedAt,
            endedAt = now,
            reason = trimmedReason
        )
        val updatedRuns = (listOf(archived) + state.runs).take(SabrCatalog.MAX_RUNS)
        store.saveRuns(updatedRuns)
        store.saveStartedAt(now)
        _uiState.update {
            it.copy(
                startedAt = now,
                nowMs = now,
                runs = updatedRuns,
                showFreshStartBanner = true
            )
        }
        viewModelScope.launch {
            delay(4000L)
            _uiState.update { it.copy(showFreshStartBanner = false) }
        }
    }

    fun dismissFreshStartBanner() {
        _uiState.update { it.copy(showFreshStartBanner = false) }
    }

    fun updateStartTime(newStartedAtMs: Long) {
        val now = System.currentTimeMillis()
        val min2000Ms = 946_684_800_000L // 2000-01-01T00:00:00Z
        val clamped = newStartedAtMs.coerceIn(min2000Ms, now)
        store.saveStartedAt(clamped)
        _uiState.update { it.copy(startedAt = clamped, nowMs = now) }
    }

    fun clearHistory() {
        store.clearRuns()
        _uiState.update { it.copy(runs = emptyList()) }
    }
}
