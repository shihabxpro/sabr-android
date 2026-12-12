package com.shihab.sabr.model

enum class AppTab {
    HOME,
    RANK,
    HISTORY,
    SETTINGS
}

enum class AppLang(val code: String) {
    BN("bn"),
    EN("en");

    companion object {
        fun fromCode(code: String?): AppLang = if (code == "en") EN else BN
    }
}

enum class ThemeMode(val code: String) {
    SYSTEM("system"),
    LIGHT("light"),
    DARK("dark");

    companion object {
        fun fromCode(code: String?): ThemeMode = when (code) {
            "light" -> LIGHT
            "dark" -> DARK
            else -> SYSTEM
        }
    }
}

enum class HistoryFilter {
    ALL,
    ACTIVE,
    RESET
}

data class RankInfo(
    val days: Int,
    val bn: String,
    val en: String
) {
    fun nameFor(lang: AppLang): String = if (lang == AppLang.EN) en else bn
}

data class DailyQuote(
    val bn: String,
    val en: String
) {
    fun textFor(lang: AppLang): String = if (lang == AppLang.EN) en else bn
}

data class StreakRun(
    val days: Int,
    val rankIndex: Int,
    val startedAt: Long,
    val endedAt: Long,
    val reason: String
)

data class QuickReasonChip(
    val key: String,
    val bn: String,
    val en: String
) {
    fun labelFor(lang: AppLang): String = if (lang == AppLang.EN) en else bn
}

object SabrCatalog {
    const val DAY_MS = 86_400_000L
    const val MAX_RUNS = 30
    const val MAX_REASON_LENGTH = 300

    val RANKS: List<RankInfo> = listOf(
        RankInfo(0, "নবীন", "Beginner"),
        RankInfo(3, "জাগরণ", "Awakening"),
        RankInfo(7, "সুশৃঙ্খল", "Disciplined"),
        RankInfo(14, "একাগ্র", "Focused"),
        RankInfo(21, "অবিচল", "Resilient"),
        RankInfo(30, "যোদ্ধা", "Warrior"),
        RankInfo(45, "রক্ষক", "Guardian"),
        RankInfo(60, "শীর্ষ", "Elite"),
        RankInfo(90, "মাস্টার", "Master"),
        RankInfo(120, "কিংবদন্তি", "Legend"),
        RankInfo(180, "গ্র্যান্ডমাস্টার", "Grandmaster"),
        RankInfo(365, "চ্যাম্পিয়ন", "Champion")
    )

    val QUOTES: List<DailyQuote> = listOf(
        DailyQuote(
            bn = "যে আনন্দ কয়েক মুহূর্তের, তার জন্য নিজের দীর্ঘমেয়াদি শান্তি বিসর্জন দিও না।",
            en = "Don't trade your long-term peace for a joy that lasts a few minutes."
        ),
        DailyQuote(
            bn = "আজকের কয়েক মিনিটের ধৈর্য কাল তোমাকে নিজের ওপর গর্ব করার সুযোগ দিতে পারে।",
            en = "A few minutes of patience today can give you a reason to be proud tomorrow."
        ),
        DailyQuote(
            bn = "তুমি দুর্বল নও — তুমি শুধু এমন এক অভ্যাসের সঙ্গে লড়ছ, যা তোমাকে বারবার নিজের কাছেই হারিয়ে দেয়।",
            en = "You're not weak. You're fighting a habit that keeps making you lose to yourself."
        ),
        DailyQuote(
            bn = "নিজের কাছে দেওয়া প্রতিশ্রুতি রক্ষা করাই আত্মসম্মানের প্রথম ধাপ।",
            en = "Keeping the promise you made to yourself is the first step to self-respect."
        ),
        DailyQuote(
            bn = "সব ইচ্ছা পূরণ করতে হয় না — কিছু ইচ্ছাকে জয় করতে হয়।",
            en = "Not every urge has to be fulfilled. Some have to be beaten."
        ),
        DailyQuote(
            bn = "তোমার ভবিষ্যৎ বদলাবে সেদিন, যেদিন তুমি মুহূর্তের ইচ্ছার চেয়ে নিজের সিদ্ধান্তকে বেশি গুরুত্ব দেবে।",
            en = "Your future changes the day you value your decision more than the urge of the moment."
        ),
        DailyQuote(
            bn = "একাকী মুহূর্তে নেওয়া সিদ্ধান্তই তোমার চরিত্র গড়ে দেয়।",
            en = "The decisions you make when no one is watching are the ones that shape you."
        ),
        DailyQuote(
            bn = "একবার ‘না’ বললে বুঝবে — ইচ্ছাটা তোমার চেয়ে বড় নয়।",
            en = "Say no once, and you'll see: the urge is not bigger than you."
        ),
        DailyQuote(
            bn = "তুমি আজ যা বেছে নিচ্ছ, কাল সেটাই তোমার স্বাভাবিক হয়ে উঠবে।",
            en = "What you choose today will feel normal tomorrow."
        ),
        DailyQuote(
            bn = "নিজের ওপর ভরসা ফেরে ছোট ছোট সিদ্ধান্তে, বড় বড় প্রতিশ্রুতিতে নয়।",
            en = "Self-trust is rebuilt by small decisions, not grand promises."
        )
    )

    val QUICK_CHIPS: List<QuickReasonChip> = listOf(
        QuickReasonChip("porn", "পর্ন", "Porn"),
        QuickReasonChip("facebook", "ফেসবুক", "Facebook"),
        QuickReasonChip("instagram", "ইনস্টাগ্রাম", "Instagram"),
        QuickReasonChip("social", "সোশ্যাল", "Social"),
        QuickReasonChip("web", "ওয়েব", "Web")
    )

    fun rankIndexForDays(days: Int): Int {
        var idx = 0
        for (i in RANKS.indices) {
            if (days >= RANKS[i].days) idx = i
        }
        return idx
    }
}
