package com.example.demoproject

import com.example.demoproject.data.remote.dto.CfProblem
import com.example.demoproject.data.remote.dto.CfSubmission
import com.example.demoproject.domain.countSolvedProblems
import junit.framework.TestCase.assertEquals
import org.junit.Test

class CodeforcesSolvedCounterTest {
    private val problemA = CfProblem(contestId = 1520, index = "A", name = "Problem A")
    private val problemB = CfProblem(contestId = 1520, index = "B", name = "Problem B")

    @Test
    fun noSubmissions_returnsZero() {
        assertEquals(0, countSolvedProblems(emptyList()))
    }

    @Test
    fun sameProblemSolvedTwice_countsOnce() {
        val submissions = listOf(CfSubmission("OK", problemA), CfSubmission("OK", problemA))
        assertEquals(1, countSolvedProblems(submissions))
    }

    // TODO 2: two different problems, both "OK" → 2
    @Test
    fun twoSolvedProblems() {
        val submissions = listOf(CfSubmission("OK", problemA), CfSubmission("OK", problemB))
        assertEquals(2, countSolvedProblems(submissions))
    }
    // TODO 3: one problem with "WRONG_ANSWER" → 0
    @Test
    fun oneWrongSolved() {
        val submissions = listOf(CfSubmission("WRONG_ANSWER", problemA))
        assertEquals(0, countSolvedProblems(submissions))
    }
}