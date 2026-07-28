package com.digiglane.seoaudit.rule

import org.jsoup.Jsoup
import org.junit.jupiter.api.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class OpenGraphRuleTest {

	private val rule = OpenGraphRule()

	@Test
	fun `aucune balise open graph declenche trois avertissements`() {
		val document = Jsoup.parse("<html><head></head></html>")

		val findings = rule.evaluate(document)

		assertEquals(3, findings.size)
	}

	@Test
	fun `og title present mais og description et og image absentes`() {
		val document = Jsoup.parse("""<html><head><meta property="og:title" content="Mon titre"></head></html>""")

		val findings = rule.evaluate(document)

		assertEquals(2, findings.size)
		assertTrue(findings.any { it.rule == "OG_DESCRIPTION_MISSING" })
		assertTrue(findings.any { it.rule == "OG_IMAGE_MISSING" })
	}

	@Test
	fun `toutes les balises open graph presentes ne declenchent rien`() {
		val document = Jsoup.parse(
			"""<html><head>
				<meta property="og:title" content="Mon titre">
				<meta property="og:description" content="Ma description">
				<meta property="og:image" content="https://example.com/image.jpg">
			</head></html>"""
		)

		val findings = rule.evaluate(document)

		assertTrue(findings.isEmpty())
	}

}
