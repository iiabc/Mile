package com.hiusers.mile.util

/**
 * 字符串工具类
 *
 * @author Mile
 */

/**
 * 通配符匹配函数
 * 支持 * 通配符，匹配任意字符序列
 *
 * @param pattern 通配符模式，如 "abc*", "*abc", "abc*def" 等
 * @param text 要匹配的文本
 * @param ignoreCase 是否忽略大小写，默认为 true
 * @return 如果文本匹配模式则返回 true，否则返回 false
 *
 * @example
 * ```
 * matchWildcard("abc*", "abc1") // true
 * matchWildcard("abc*", "abc123") // true
 * matchWildcard("*abc", "123abc") // true
 * matchWildcard("*abc", "abc") // true
 * matchWildcard("abc", "abc") // true
 * matchWildcard("abc*def", "abc123def") // true
 * ```
 */
fun matchWildcard(pattern: String, text: String, ignoreCase: Boolean = true): Boolean {
    // 如果模式为空，只匹配空文本
    if (pattern.isEmpty()) {
        return text.isEmpty()
    }

    // 如果文本为空，只有模式为 * 或空时才匹配
    if (text.isEmpty()) {
        return pattern == "*" || pattern.isEmpty()
    }

    // 将通配符模式转换为正则表达式
    // 转义正则表达式特殊字符，但保留 *
    val regexPattern = pattern
        .replace("\\", "\\\\")  // 先转义反斜杠
        .replace(".", "\\.")
        .replace("^", "\\^")
        .replace("$", "\\$")
        .replace("[", "\\[")
        .replace("]", "\\]")
        .replace("(", "\\(")
        .replace(")", "\\)")
        .replace("{", "\\{")
        .replace("}", "\\}")
        .replace("+", "\\+")
        .replace("?", "\\?")
        .replace("|", "\\|")
        .replace("*", ".*")  // 将 * 转换为 .*（匹配任意字符序列）

    // 使用正则表达式进行匹配
    val regex = if (ignoreCase) {
        Regex(regexPattern, RegexOption.IGNORE_CASE)
    } else {
        Regex(regexPattern)
    }

    return regex.matches(text)
}

/**
 * 检查文本是否匹配任意一个通配符模式
 *
 * @param patterns 通配符模式列表
 * @param text 要匹配的文本
 * @param ignoreCase 是否忽略大小写，默认为 true
 * @return 如果文本匹配任意一个模式则返回 true，否则返回 false
 */
fun matchAnyWildcard(patterns: List<String>, text: String, ignoreCase: Boolean = true): Boolean {
    return patterns.any { matchWildcard(it, text, ignoreCase) }
}
