package com.digiglane.seoaudit.rule

import org.jsoup.Jsoup
import org.junit.jupiter.api.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class HttpsRuleTest {

	private val rule = HttpsRule()

	@Test
	fun `une page en http declenche une erreur critique`() {
		val document = Jsoup.parse("<html></html>", "http://example.com")

		val findings = rule.evaluate(document)

		assertEquals(1, findings.size)
		assertEquals("NOT_HTTPS", findings.first().rule)
	}

	@Test
	fun `une page en https ne declenche rien`() {
		val document = Jsoup.parse("<html></html>", "https://example.com")

		val findings = rule.evaluate(document)

		assertTrue(findings.isEmpty())
	}

}
