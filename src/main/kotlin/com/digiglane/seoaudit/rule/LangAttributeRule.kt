package com.digiglane.seoaudit.rule

import com.digiglane.seoaudit.model.Finding
import com.digiglane.seoaudit.model.Severity
import org.jsoup.nodes.Document
import org.springframework.stereotype.Component

@Component
class LangAttributeRule : SeoRule {

	override fun evaluate(document: Document): List<Finding> {
		val lang = document.select("html").first()?.attr("lang")

		if (!lang.isNullOrBlank()) {
			return emptyList()
		}

		return listOf(
			Finding(
				rule = "LANG_MISSING",
				severity = Severity.MOYEN,
				message = "L'attribut lang est absent de la balise <html>."
			)
		)
	}

}
