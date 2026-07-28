package com.digiglane.seoaudit.service

import org.jsoup.Jsoup
import org.jsoup.nodes.Document
import org.springframework.stereotype.Service
import java.io.IOException

@Service
class HtmlFetcher {

	fun fetch(url: String): Document {
		return try {
			Jsoup.connect(url)
				.userAgent("Mozilla/5.0 (compatible; SeoAuditBot/1.0)")
				.timeout(10_000)
				.get()
		} catch (e: IOException) {
			throw UrlUnreachableException(url, e)
		}
	}

}
