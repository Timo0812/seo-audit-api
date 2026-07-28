package com.digiglane.seoaudit.service

import com.digiglane.seoaudit.model.AuditReport
import com.digiglane.seoaudit.rule.SeoRule
import org.springframework.stereotype.Service

@Service
class AuditService(
	private val htmlFetcher: HtmlFetcher,
	private val rules: List<SeoRule>,
	private val scoreCalculator: ScoreCalculator
) {

	fun audit(url: String): AuditReport {
		val document = htmlFetcher.fetch(url)
		val findings = rules.flatMap { it.evaluate(document) }
		val score = scoreCalculator.calculate(findings)

		return AuditReport(url = url, score = score, findings = findings)
	}

}
