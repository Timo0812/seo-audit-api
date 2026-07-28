package com.digiglane.seoaudit.service

import com.digiglane.seoaudit.model.Finding
import com.digiglane.seoaudit.model.Severity
import org.junit.jupiter.api.Test
import kotlin.test.assertEquals

class ScoreCalculatorTest {

	private val calculator = ScoreCalculator()

	@Test
	fun `aucun constat donne un score parfait`() {
		assertEquals(100, calculator.calculate(emptyList()))
	}

	@Test
	fun `un constat critique retire 20 points`() {
		val findings = listOf(Finding(rule = "X", severity = Severity.CRITIQUE, message = "..."))

		assertEquals(80, calculator.calculate(findings))
	}

	@Test
	fun `plusieurs constats cumulent les penalites`() {
		val findings = listOf(
			Finding(rule = "A", severity = Severity.CRITIQUE, message = "..."),
			Finding(rule = "B", severity = Severity.IMPORTANT, message = "..."),
			Finding(rule = "C", severity = Severity.MOYEN, message = "...")
		)

		assertEquals(65, calculator.calculate(findings))
	}

	@Test
	fun `le score ne descend jamais sous zero`() {
		val findings = (1..10).map { Finding(rule = "X", severity = Severity.CRITIQUE, message = "...") }

		assertEquals(0, calculator.calculate(findings))
	}

}
