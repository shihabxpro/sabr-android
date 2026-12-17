package com.shihab.sabr

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Modifier
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.github.takahirom.roborazzi.captureRoboImage
import com.shihab.sabr.model.AppLang
import com.shihab.sabr.model.AppTab
import com.shihab.sabr.model.SabrCatalog
import com.shihab.sabr.model.StreakRun
import com.shihab.sabr.model.ThemeMode
import com.shihab.sabr.ui.screens.HistoryScreen
import com.shihab.sabr.ui.screens.HomeScreen
import com.shihab.sabr.ui.screens.RankScreen
import com.shihab.sabr.ui.screens.SettingsScreen
import com.shihab.sabr.ui.screens.SosScreen
import com.shihab.sabr.ui.theme.LocalSabrPalette
import com.shihab.sabr.ui.theme.LocalSabrReducedMotion
import com.shihab.sabr.ui.theme.SabrTheme
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.annotation.Config
import org.robolectric.annotation.GraphicsMode

@RunWith(AndroidJUnit4::class)
@GraphicsMode(GraphicsMode.Mode.NATIVE)
@Config(sdk = [35], qualifiers = "w411dp-h891dp-xhdpi")
class SabrScreenshotTest {

    private val now = 1_792_000_000_000L
    private val day = SabrCatalog.DAY_MS

    private fun state(
        lang: AppLang = AppLang.BN,
        theme: ThemeMode = ThemeMode.LIGHT,
        tab: AppTab = AppTab.HOME
    ): SabrUiState {
        val runs = listOf(
            StreakRun(21, 4, now - 44 * day, now - 23 * day, "পর্ন দেখেছি"),
            StreakRun(9, 2, now - 53 * day, now - 44 * day, "ইনস্টাগ্রামে অনুপযুক্ত কনটেন্ট"),
            StreakRun(23, 4, now - 76 * day, now - 53 * day, "অন্য ওয়েবসাইট বা অ্যাপ")
        )
        return SabrUiState(
            currentTab = tab,
            startedAt = now - 23 * day,
            nowMs = now,
            runs = runs,
            lang = lang,
            themeMode = theme
        )
    }

    private fun shot(name: String, content: @Composable () -> Unit) {
        captureRoboImage("build/screenshots/$name.png") {
            content()
        }
    }

    @Composable
    private fun Shell(
        state: SabrUiState,
        tab: AppTab,
        screen: @Composable () -> Unit
    ) {
        val palette = LocalSabrPalette.current
        CompositionLocalProvider(LocalSabrReducedMotion provides true) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .background(palette.bg)
            ) {
                SabrTopBar(
                    lang = state.lang,
                    privacyBlur = false,
                    onToggleBlur = {},
                    onOpenSos = {}
                )
                Box(modifier = Modifier.weight(1f)) {
                    screen()
                }
                SabrBottomBar(
                    currentTab = tab,
                    lang = state.lang,
                    onSelectTab = {}
                )
            }
        }
    }

    @Test
    fun homeBengaliLight() {
        val st = state()
        shot("home-bn-light") {
            SabrTheme(st.themeMode, st.lang) {
                Shell(st, AppTab.HOME) {
                    HomeScreen(st, onResetStreak = {})
                }
            }
        }
    }

    @Test
    fun homeEnglishDark() {
        val st = state(lang = AppLang.EN, theme = ThemeMode.DARK)
        shot("home-en-dark") {
            SabrTheme(st.themeMode, st.lang) {
                Shell(st, AppTab.HOME) {
                    HomeScreen(st, onResetStreak = {})
                }
            }
        }
    }

    @Test
    fun rankBengaliLight() {
        val st = state(tab = AppTab.RANK)
        shot("rank-bn-light") {
            SabrTheme(st.themeMode, st.lang) {
                Shell(st, AppTab.RANK) {
                    RankScreen(st)
                }
            }
        }
    }

    @Test
    fun historyBengaliLight() {
        val st = state(tab = AppTab.HISTORY)
        shot("history-bn-light") {
            SabrTheme(st.themeMode, st.lang) {
                Shell(st, AppTab.HISTORY) {
                    HistoryScreen(st, onSelectFilter = {}, onClearHistory = {})
                }
            }
        }
    }

    @Test
    fun settingsBengaliDark() {
        val st = state(tab = AppTab.SETTINGS, theme = ThemeMode.DARK)
        shot("settings-bn-dark") {
            SabrTheme(st.themeMode, st.lang) {
                Shell(st, AppTab.SETTINGS) {
                    SettingsScreen(
                        state = st,
                        onUpdateStartTime = {},
                        onSelectLang = {},
                        onSelectTheme = {}
                    )
                }
            }
        }
    }

    @Test
    fun sosIntroBengaliLight() {
        val st = state()
        shot("sos-bn-light") {
            SabrTheme(st.themeMode, st.lang) {
                CompositionLocalProvider(LocalSabrReducedMotion provides true) {
                    SosScreen(lang = st.lang, onClose = {})
                }
            }
        }
    }
}
