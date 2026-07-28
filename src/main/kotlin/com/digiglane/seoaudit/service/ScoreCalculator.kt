package com.digiglane.seoaudit.service

import com.digiglane.seoaudit.model.Finding
import com.digiglane.seoaudit.model.Severity
import org.springframework.stereotype.Component

@Component
class ScoreCalculator {

	fun calculate(findings: List<Finding>): Int {
		val penalty = findings.sumOf { finding ->
			when (finding.severity) {
				Severity.CRITIQUE -> 20
				Severity.IMPORTANT -> 10
				Severity.MOYEN -> 5
			}
		}

		return (100 - penalty).coerceIn(0, 100)
	}

}
