package com.digiglane.seoaudit.rule

import org.jsoup.Jsoup
import org.junit.jupiter.api.Test
import kotlin.test.assertTrue
import kotlin.test.assertEquals

class HeadingStructureRuleTest {

	private val rule = HeadingStructureRule()

	@Test
	fun `aucun h1 declenche une erreur critique`() {
		val document = Jsoup.parse("<html><body><h2>Sous-titre</h2></body></html>")

		val findings = rule.evaluate(document)

		assertTrue(findings.any { it.rule == "H1_MISSING" })
	}

	@Test
	fun `plusieurs h1 declenchent un avertissement`() {
		val document = Jsoup.parse("<html><body><h1>Un</h1><h1>Deux</h1></body></html>")

		val findings = rule.evaluate(document)

		assertTrue(findings.any { it.rule == "H1_MULTIPLE" })
	}

	@Test
	fun `un saut de niveau est detecte`() {
		val document = Jsoup.parse("<html><body><h1>Titre</h1><h3>Sous-sous-titre sans h2</h3></body></html>")

		val findings = rule.evaluate(document)

		assertTrue(findings.any { it.rule == "HEADING_HIERARCHY_SKIP" })
	}

	@Test
	fun `une hierarchie correcte ne declenche rien`() {
		val document = Jsoup.parse("<html><body><h1>Titre</h1><h2>Section</h2><h2>Section</h2><h3>Sous-section</h3></body></html>")

		val findings = rule.evaluate(document)

		assertEquals(0, findings.size)
	}

}
