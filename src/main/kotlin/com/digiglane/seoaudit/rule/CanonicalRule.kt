package com.digiglane.seoaudit.rule

import com.digiglane.seoaudit.model.Finding
import com.digiglane.seoaudit.model.Severity
import org.jsoup.nodes.Document
import org.springframework.stereotype.Component

@Component
class CanonicalRule : SeoRule {

	override fun evaluate(document: Document): List<Finding> {
		val canonical = document.select("link[rel=canonical]").first()?.attr("href")

		if (!canonical.isNullOrBlank()) {
			return emptyList()
		}

		return listOf(
			Finding(
				rule = "CANONICAL_MISSING",
				severity = Severity.MOYEN,
				message = "Aucune balise <link rel=\"canonical\"> trouvée."
			)
		)
	}

}
