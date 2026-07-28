package com.digiglane.seoaudit.rule

import org.jsoup.Jsoup
import org.junit.jupiter.api.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class ImageAltRuleTest {

	private val rule = ImageAltRule()

	@Test
	fun `une image sans alt declenche un avertissement`() {
		val document = Jsoup.parse("""<html><body><img src="photo.jpg"></body></html>""")

		val findings = rule.evaluate(document)

		assertEquals(1, findings.size)
		assertEquals("IMAGES_MISSING_ALT", findings.first().rule)
	}

	@Test
	fun `une image avec alt vide compte comme manquante`() {
		val document = Jsoup.parse("""<html><body><img src="photo.jpg" alt=""></body></html>""")

		val findings = rule.evaluate(document)

		assertEquals(1, findings.size)
	}

	@Test
	fun `une image avec alt rempli ne declenche rien`() {
		val document = Jsoup.parse("""<html><body><img src="photo.jpg" alt="Une photo"></body></html>""")

		val findings = rule.evaluate(document)

		assertTrue(findings.isEmpty())
	}

	@Test
	fun `aucune image ne declenche rien`() {
		val document = Jsoup.parse("<html><body></body></html>")

		val findings = rule.evaluate(document)

		assertTrue(findings.isEmpty())
	}

}
