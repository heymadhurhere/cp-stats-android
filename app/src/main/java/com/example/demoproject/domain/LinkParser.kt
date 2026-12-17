package com.example.demoproject.domain

import java.net.URI
import java.net.URISyntaxException

sealed interface LinkParseResult {
    data class Valid(val url: String, val platform: Platform, val label: String) : LinkParseResult
    data class Invalid(val reason: String) : LinkParseResult
}

fun parseLink(raw: String): LinkParseResult {
    val text = raw.trim()
    if (text.isEmpty()) return LinkParseResult.Invalid("Paste a link first")

    val withScheme = if ("://" in text) text else "https://$text"
    val uri = try {
        URI(withScheme)
    } catch (e: URISyntaxException) {
        return LinkParseResult.Invalid("That doesn't look like a link")
    }

    val scheme = uri.scheme?.lowercase()
    if (scheme != "http" && scheme != "https") {
        return LinkParseResult.Invalid("Only http and https links are allowed")
    }

    val host = uri.host?.lowercase()?.removePrefix("www.")
    if (host == null || "." !in host) {
        return LinkParseResult.Invalid("That doesn't look like a link")
    }

    val platform = when {
        host == "codeforces.com" || host.endsWith(".codeforces.com") -> Platform.CODEFORCES
        // TODO 1: "leetcode.com" → Platform.LEETCODE
        host == "leetcode.com" || host.endsWith(".leetcode.com") -> Platform.LEETCODE
        else -> Platform.OTHER
    }
    val segments = uri.path.orEmpty().split("/").filter { it.isNotBlank() }
    return LinkParseResult.Valid(withScheme, platform, makeLabel(platform, host, segments))
}

private fun makeLabel(platform: Platform, host: String, segments: List<String>): String =
    when (platform) {
        Platform.CODEFORCES -> codeforcesLabel(segments)
        Platform.LEETCODE ->
            if (segments.size >= 2 && segments[0] == "problems") segments[1] else "LeetCode link"
        Platform.OTHER -> host
    }

private fun codeforcesLabel(segments: List<String>): String = when {
    segments.size >= 4 && segments[0] == "problemset" && segments[1] == "problem" ->
        "CF ${segments[2]}${segments[3]}"
    // TODO 2: handle contest links
    segments.size >= 4 && segments[0] == "contest" && segments[2] == "problem" ->
        "CF ${segments[1]}${segments[3]}"
    else -> "Codeforces link"
}