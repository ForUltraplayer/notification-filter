// @file KeywordRules.kt
// @author: ForUltraplayer
// @brief Convert simple user keywords to literal global notification rules.
package ru.krestnikov.pushfilter.data

enum class KeywordError { EMPTY, TOO_LONG, DUPLICATE }

object KeywordRules {
    const val MAX_LENGTH = 120

    fun validate(input: String, rules: List<FilterRule>, editingId: Long = 0L): KeywordError? {
        val keyword = input.trim()
        return when {
            keyword.isBlank() -> KeywordError.EMPTY
            keyword.length > MAX_LENGTH -> KeywordError.TOO_LONG
            rules.any { (editingId == 0L || it.id != editingId) && it.name.equals(keyword, ignoreCase = true) } -> KeywordError.DUPLICATE
            else -> null
        }
    }

    fun create(input: String, original: FilterRule? = null): FilterRule {
        val keyword = input.trim()
        require(keyword.isNotBlank() && keyword.length <= MAX_LENGTH)
        return FilterRule(
            id = original?.id ?: 0L,
            name = keyword,
            packageName = ALL_APPS,
            mode = RuleMode.BLOCK,
            pattern = escapeRegexLiteral(keyword),
            target = MatchTarget.BOTH,
            caseSensitive = false,
            enabled = true,
            createdAt = original?.createdAt ?: 0L,
        )
    }

    /**
     * Whether the keyword list can show [rule] truthfully. It presents every entry as an active
     * block for all apps, so an allowing rule there would silently drop everything it does not
     * match, and a disabled or single-app rule would look like it covers every app.
     */
    fun isSupported(rule: FilterRule): Boolean =
        rule.mode == RuleMode.BLOCK && rule.enabled && rule.packageName == ALL_APPS

    /** Unnamed rules from the old regex editor have nothing but their pattern to show. */
    fun label(rule: FilterRule): String = rule.name.ifBlank { rule.pattern }

    /**
     * Imported rules that are [isSupported] and whose keyword is not stored yet, compared like
     * [validate] does, so importing the same backup twice adds nothing. Unnamed rules from the
     * old regex editor are never treated as duplicates.
     */
    fun newOnly(imported: List<FilterRule>, existing: List<FilterRule>): List<FilterRule> {
        val seen = existing.mapTo(mutableSetOf()) { it.name.trim().lowercase() }
        return imported.filter { isSupported(it) && (it.name.isBlank() || seen.add(it.name.trim().lowercase())) }
    }
}
