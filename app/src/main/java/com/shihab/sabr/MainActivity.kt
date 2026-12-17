@file:OptIn(androidx.compose.material3.ExperimentalMaterial3ExpressiveApi::class)

package com.shihab.sabr

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.Crossfade
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.EmojiEvents
import androidx.compose.material.icons.outlined.History
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material.icons.outlined.Visibility
import androidx.compose.material.icons.outlined.VisibilityOff
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialShapes
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.ShortNavigationBar
import androidx.compose.material3.ShortNavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.material3.toShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.shihab.sabr.i18n.SabrStrings
import com.shihab.sabr.ui.components.ExpressiveBrandMark
import com.shihab.sabr.ui.components.MorphIconBadge
import com.shihab.sabr.ui.theme.LocalSabrFonts
import com.shihab.sabr.model.AppLang
import com.shihab.sabr.model.AppTab
import com.shihab.sabr.ui.screens.HistoryScreen
import com.shihab.sabr.ui.screens.HomeScreen
import com.shihab.sabr.ui.screens.RankScreen
import com.shihab.sabr.ui.screens.SettingsScreen
import com.shihab.sabr.ui.screens.SosScreen
import com.shihab.sabr.ui.theme.LocalSabrPalette
import com.shihab.sabr.ui.theme.SabrTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val vm: SabrViewModel = viewModel()
            val state by vm.uiState.collectAsStateWithLifecycle()

            SabrTheme(
                themeMode = state.themeMode,
                lang = state.lang
            ) {
                SabrAppShell(
                    state = state,
                    vm = vm
                )
            }
        }
    }
}

@Composable
private fun SabrAppShell(
    state: SabrUiState,
    vm: SabrViewModel
) {
    val palette = LocalSabrPalette.current
    val fonts = LocalSabrFonts.current
    val lang = state.lang

    BackHandler(enabled = state.isSosOpen) {
        vm.closeSos()
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(palette.bg)
    ) {
        Scaffold(
            containerColor = palette.bg,
            contentWindowInsets = WindowInsets(0, 0, 0, 0),
            topBar = {
                SabrTopBar(
                    lang = lang,
                    privacyBlur = state.privacyBlur,
                    onToggleBlur = { vm.togglePrivacyBlur() },
                    onOpenSos = { vm.openSos() }
                )
            },
            bottomBar = {
                SabrBottomBar(
                    currentTab = state.currentTab,
                    lang = lang,
                    onSelectTab = { vm.selectTab(it) }
                )
            }
        ) { innerPadding ->
            val blurModifier = if (state.privacyBlur) {
                Modifier.blur(18.dp)
            } else {
                Modifier
            }
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .then(blurModifier)
            ) {
                Crossfade(
                    targetState = state.currentTab,
                    animationSpec = tween(durationMillis = 240),
                    label = "tab-content"
                ) { tab ->
                    when (tab) {
                        AppTab.HOME -> HomeScreen(
                            state = state,
                            onResetStreak = { vm.resetStreak(it) },
                            modifier = Modifier.fillMaxSize()
                        )
                        AppTab.RANK -> RankScreen(
                            state = state,
                            modifier = Modifier.fillMaxSize()
                        )
                        AppTab.HISTORY -> HistoryScreen(
                            state = state,
                            onSelectFilter = { vm.setHistoryFilter(it) },
                            onClearHistory = { vm.clearHistory() },
                            modifier = Modifier.fillMaxSize()
                        )
                        AppTab.SETTINGS -> SettingsScreen(
                            state = state,
                            onUpdateStartTime = { vm.updateStartTime(it) },
                            onSelectLang = { vm.setLang(it) },
                            onSelectTheme = { vm.setThemeMode(it) },
                            modifier = Modifier.fillMaxSize()
                        )
                    }
                }
            }
        }

        AnimatedVisibility(
            visible = state.isSosOpen,
            enter = fadeIn(),
            exit = fadeOut()
        ) {
            SosScreen(
                lang = lang,
                onClose = { vm.closeSos() },
                modifier = Modifier
                    .statusBarsPadding()
                    .navigationBarsPadding()
            )
        }
    }
}

@Composable
internal fun SabrTopBar(
    lang: AppLang,
    privacyBlur: Boolean,
    onToggleBlur: () -> Unit,
    onOpenSos: () -> Unit
) {
    val palette = LocalSabrPalette.current
    val fonts = LocalSabrFonts.current
    val blurProgress = animateFloatAsState(
        targetValue = if (privacyBlur) 1f else 0f,
        animationSpec = MaterialTheme.motionScheme.slowEffectsSpec(),
        label = "privacy-morph"
    )

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(palette.bg)
            .statusBarsPadding()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(86.dp)
                .padding(horizontal = 16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                ExpressiveBrandMark(size = 50.dp)
                Spacer(modifier = Modifier.width(11.dp))
                Column {
                    Text(
                        text = SabrStrings.t("সবর", "Sabr", lang),
                        fontFamily = fonts.display,
                        fontWeight = FontWeight.Black,
                        fontSize = if (lang == AppLang.BN) 38.sp else 33.sp,
                        lineHeight = if (lang == AppLang.BN) 44.sp else 35.sp,
                        letterSpacing = (-0.4).sp,
                        color = palette.ink
                    )
                    Text(
                        text = SabrStrings.t("ধৈর্যের দিন গণনা", "A calm day counter", lang),
                        fontFamily = fonts.body,
                        fontWeight = FontWeight.SemiBold,
                        fontSize = if (lang == AppLang.BN) 12.sp else 11.sp,
                        lineHeight = 16.sp,
                        letterSpacing = 0.5.sp,
                        color = palette.muted
                    )
                }
            }

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Box(
                    modifier = Modifier
                        .clip(MaterialShapes.Cookie4Sided.toShape())
                        .clickable(onClick = onToggleBlur)
                        .padding(3.dp)
                ) {
                    MorphIconBadge(
                        from = MaterialShapes.Cookie4Sided,
                        to = MaterialShapes.SoftBurst,
                        progress = blurProgress,
                        container = if (privacyBlur) palette.accent else palette.surface,
                        contentColor = if (privacyBlur) palette.onAccent else palette.muted,
                        borderColor = if (privacyBlur) palette.accent else palette.lineSoft,
                        icon = if (privacyBlur) Icons.Outlined.VisibilityOff else Icons.Outlined.Visibility,
                        size = 42.dp,
                        iconSize = 21.dp
                    )
                }

                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(22.dp))
                        .background(palette.dangerWash)
                        .border(1.5.dp, palette.dangerLine, RoundedCornerShape(22.dp))
                        .clickable(onClick = onOpenSos)
                        .padding(horizontal = 16.dp, vertical = 10.dp)
                ) {
                    Text(
                        text = "SOS",
                        fontFamily = fonts.body,
                        fontWeight = FontWeight.ExtraBold,
                        fontSize = 14.sp,
                        letterSpacing = 0.5.sp,
                        color = palette.danger
                    )
                }
            }
        }
        HorizontalDivider(color = palette.lineSoft, thickness = 1.dp)
    }
}

@Composable
internal fun SabrBottomBar(
    currentTab: AppTab,
    lang: AppLang,
    onSelectTab: (AppTab) -> Unit
) {
    val palette = LocalSabrPalette.current
    val fonts = LocalSabrFonts.current

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(palette.tabbar)
    ) {
        HorizontalDivider(color = palette.lineSoft, thickness = 1.dp)
        ShortNavigationBar(
            containerColor = palette.tabbar,
            contentColor = palette.ink
        ) {
            BottomTabItem(
                icon = Icons.Outlined.Home,
                label = SabrStrings.t("হোম", "Home", lang),
                selected = currentTab == AppTab.HOME,
                onClick = { onSelectTab(AppTab.HOME) }
            )
            BottomTabItem(
                icon = Icons.Outlined.EmojiEvents,
                label = SabrStrings.t("র‍্যাঙ্ক", "Rank", lang),
                selected = currentTab == AppTab.RANK,
                onClick = { onSelectTab(AppTab.RANK) }
            )
            BottomTabItem(
                icon = Icons.Outlined.History,
                label = SabrStrings.t("হিস্টরি", "History", lang),
                selected = currentTab == AppTab.HISTORY,
                onClick = { onSelectTab(AppTab.HISTORY) }
            )
            BottomTabItem(
                icon = Icons.Outlined.Settings,
                label = SabrStrings.t("সেটিংস", "Settings", lang),
                selected = currentTab == AppTab.SETTINGS,
                onClick = { onSelectTab(AppTab.SETTINGS) }
            )
        }
    }
}

@Composable
private fun BottomTabItem(
    icon: ImageVector,
    label: String,
    selected: Boolean,
    onClick: () -> Unit
) {
    val fonts = LocalSabrFonts.current

    ShortNavigationBarItem(
        selected = selected,
        onClick = onClick,
        icon = {
            Icon(
                imageVector = icon,
                contentDescription = label,
                modifier = Modifier.size(22.dp)
            )
        },
        label = {
            Text(
                text = label,
                fontFamily = fonts.body,
                fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Normal,
                fontSize = 11.sp,
                maxLines = 1
            )
        }
    )
}
