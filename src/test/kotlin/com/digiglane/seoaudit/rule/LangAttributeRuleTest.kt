package com.digiglane.seoaudit.rule

import org.jsoup.Jsoup
import org.junit.jupiter.api.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class LangAttributeRuleTest {

	private val rule = LangAttributeRule()

	@Test
	fun `lang absent declenche un avertissement`() {
		val document = Jsoup.parse("<html><head></head></html>")

		val findings = rule.evaluate(document)

		assertEquals(1, findings.size)
		assertEquals("LANG_MISSING", findings.first().rule)
	}

	@Test
	fun `lang present ne declenche rien`() {
		val document = Jsoup.parse("""<html lang="fr"><head></head></html>""")

		val findings = rule.evaluate(document)

		assertTrue(findings.isEmpty())
	}

}
