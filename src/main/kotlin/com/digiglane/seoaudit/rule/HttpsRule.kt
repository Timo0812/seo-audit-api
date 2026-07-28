package com.digiglane.seoaudit.rule

import com.digiglane.seoaudit.model.Finding
import com.digiglane.seoaudit.model.Severity
import org.jsoup.nodes.Document
import org.springframework.stereotype.Component

@Component
class HttpsRule : SeoRule {

	override fun evaluate(document: Document): List<Finding> {
		if (document.location().startsWith("https://")) {
			return emptyList()
		}

		return listOf(
			Finding(
				rule = "NOT_HTTPS",
				severity = Severity.CRITIQUE,
				message = "La page n'est pas servie en HTTPS."
			)
		)
	}

}
