package com.digiglane.seoaudit.rule

import com.digiglane.seoaudit.model.Finding
import com.digiglane.seoaudit.model.Severity
import org.jsoup.nodes.Document
import org.springframework.stereotype.Component

@Component
class OpenGraphRule : SeoRule {

	private val requiredProperties = listOf("og:title", "og:description", "og:image")

	override fun evaluate(document: Document): List<Finding> {
		return requiredProperties.mapNotNull { property ->
			val content = document.select("meta[property=$property]").first()?.attr("content")

			if (!content.isNullOrBlank()) {
				null
			} else {
				Finding(
					rule = "OG_${property.substringAfter(":").uppercase()}_MISSING",
					severity = Severity.MOYEN,
					message = "La balise Open Graph <meta property=\"$property\"> est absente."
				)
			}
		}
	}

}
