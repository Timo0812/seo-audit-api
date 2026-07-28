package com.digiglane.seoaudit.service

import org.junit.jupiter.api.Test
import kotlin.test.assertTrue

class HtmlFetcherTest {

	private val fetcher = HtmlFetcher()

	@Test
	fun `fetch retrieves and parses a real page`() {
		val document = fetcher.fetch("https://example.com")

		assertTrue(document.title().contains("Example Domain"))
	}

}
