package com.digiglane.seoaudit.rule

import com.digiglane.seoaudit.model.Severity
import org.jsoup.Jsoup
import org.junit.jupiter.api.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class MetaDescriptionRuleTest {

	private val rule = MetaDescriptionRule()

	@Test
	fun `meta description absente declenche une erreur critique`() {
		val document = Jsoup.parse("<html><head></head><body></body></html>")

		val findings = rule.evaluate(document)

		assertEquals(1, findings.size)
		assertEquals("META_DESCRIPTION_MISSING", findings.first().rule)
		assertEquals(Severity.CRITIQUE, findings.first().severity)
	}

	@Test
	fun `meta description trop courte declenche un avertissement`() {
		val shortDescription = "a".repeat(50)
		val document = Jsoup.parse("""<html><head><meta name="description" content="$shortDescription"></head></html>""")

		val findings = rule.evaluate(document)

		assertEquals(1, findings.size)
		assertEquals("META_DESCRIPTION_TOO_SHORT", findings.first().rule)
	}

	@Test
	fun `meta description trop longue declenche un avertissement`() {
		val longDescription = "a".repeat(200)
		val document = Jsoup.parse("""<html><head><meta name="description" content="$longDescription"></head></html>""")

		val findings = rule.evaluate(document)

		assertEquals(1, findings.size)
		assertEquals("META_DESCRIPTION_TOO_LONG", findings.first().rule)
	}

	@Test
	fun `meta description de longueur correcte ne declenche rien`() {
		val okDescription = "a".repeat(140)
		val document = Jsoup.parse("""<html><head><meta name="description" content="$okDescription"></head></html>""")

		val findings = rule.evaluate(document)

		assertTrue(findings.isEmpty())
	}

}
