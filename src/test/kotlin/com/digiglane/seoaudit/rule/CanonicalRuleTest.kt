package com.digiglane.seoaudit.rule

import org.jsoup.Jsoup
import org.junit.jupiter.api.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class CanonicalRuleTest {

	private val rule = CanonicalRule()

	@Test
	fun `canonical absente declenche un avertissement`() {
		val document = Jsoup.parse("<html><head></head></html>")

		val findings = rule.evaluate(document)

		assertEquals(1, findings.size)
		assertEquals("CANONICAL_MISSING", findings.first().rule)
	}

	@Test
	fun `canonical presente ne declenche rien`() {
		val document = Jsoup.parse("""<html><head><link rel="canonical" href="https://example.com/page"></head></html>""")

		val findings = rule.evaluate(document)

		assertTrue(findings.isEmpty())
	}

}
