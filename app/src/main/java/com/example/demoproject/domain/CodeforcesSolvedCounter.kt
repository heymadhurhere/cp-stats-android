package com.example.demoproject.domain

import com.example.demoproject.data.remote.dto.CfProblem
import com.example.demoproject.data.remote.dto.CfSubmission

fun countSolvedProblems(submissions: List<CfSubmission>): Int =
    submissions
        .filter { it.verdict == "OK"  }
        .map { problemKey(it.problem) }
        .toSet()
        .size

private fun problemKey(problem: CfProblem): String =
    if (problem.contestId != null) "${problem.contestId}-${problem.index}" else problem.name