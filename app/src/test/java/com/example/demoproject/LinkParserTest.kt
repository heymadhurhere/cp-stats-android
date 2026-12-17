package com.example.demoproject

import com.example.demoproject.domain.LinkParseResult
import com.example.demoproject.domain.Platform
import com.example.demoproject.domain.parseLink
import junit.framework.TestCase.assertEquals
import junit.framework.TestCase.assertTrue
import org.junit.Test

class LinkParserTest {
    private fun assertValid(input: String, platform: Platform, label: String) {
        val result = parseLink(input) as LinkParseResult.Valid
        assertEquals(platform, result.platform)
        assertEquals(label, result.label)
    }

    private fun assertInvalid(input: String) {
        assertTrue(parseLink(input) is LinkParseResult.Invalid)
    }

    @Test
    fun blank_isInvalid() = assertInvalid("   ")

    @Test
    fun javascript_isInvalid() = assertInvalid("javascript:alert(1)")

    @Test
    fun codeforcesProblemset() =
        assertValid("https://codeforces.com/problemset/problem/1520/A", Platform.CODEFORCES, "CF 1520A")

    @Test
    fun fakeCodeforces_isOther() =
        assertValid("https://evil.com/codeforces.com", Platform.OTHER, "evil.com")

    // TODO 3: "hello" is invalid
    @Test
    fun plainText_isInvalid() = assertInvalid("hello")

    // TODO 4: "codeforces.com/contest/1520/problem/A" → CODEFORCES, "CF 1520A"
    @Test
    fun codeforcesContest_withoutScheme() =
        assertValid("codeforces.com/contest/1520/problem/A", Platform.CODEFORCES, "CF 1520A")

    // TODO 5: "https://leetcode.com/problems/two-sum/description/" → LEETCODE, "two-sum"
    @Test
    fun leetCodeProblem() =
        assertValid("https://leetcode.com/problems/two-sum/description/", Platform.LEETCODE, "two-sum")
}