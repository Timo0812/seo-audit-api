package com.digiglane.seoaudit.rule

import com.digiglane.seoaudit.model.Severity
import org.jsoup.Jsoup
import org.junit.jupiter.api.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class TitleRuleTest {

	private val rule = TitleRule()

	@Test
	fun `titre absent declenche une erreur critique`() {
		val document = Jsoup.parse("<html><head></head><body></body></html>")

		val findings = rule.evaluate(document)

		assertEquals(1, findings.size)
		assertEquals("TITLE_MISSING", findings.first().rule)
		assertEquals(Severity.CRITIQUE, findings.first().severity)
	}

	@Test
	fun `titre trop court declenche un avertissement`() {
		val document = Jsoup.parse("<html><head><title>Trop court</title></head></html>")

		val findings = rule.evaluate(document)

		assertEquals(1, findings.size)
		assertEquals("TITLE_TOO_SHORT", findings.first().rule)
		assertEquals(Severity.MOYEN, findings.first().severity)
	}

	@Test
	fun `titre trop long declenche un avertissement`() {
		val longTitle = "a".repeat(65)
		val document = Jsoup.parse("<html><head><title>$longTitle</title></head></html>")

		val findings = rule.evaluate(document)

		assertEquals(1, findings.size)
		assertEquals("TITLE_TOO_LONG", findings.first().rule)
	}

	@Test
	fun `titre de longueur correcte ne declenche rien`() {
		val document = Jsoup.parse("<html><head><title>Un titre parfaitement dimensionne pour le SEO</title></head></html>")

		val findings = rule.evaluate(document)

		assertTrue(findings.isEmpty())
	}

}
