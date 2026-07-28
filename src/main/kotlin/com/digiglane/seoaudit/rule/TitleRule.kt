package com.digiglane.seoaudit.rule

import com.digiglane.seoaudit.model.Finding
import com.digiglane.seoaudit.model.Severity
import org.jsoup.nodes.Document
import org.springframework.stereotype.Component

@Component
class TitleRule : SeoRule {

	override fun evaluate(document: Document): List<Finding> {
		val title = document.select("title").first()?.text()?.trim()

		return when {
			title.isNullOrEmpty() -> listOf(
				Finding(
					rule = "TITLE_MISSING",
					severity = Severity.CRITIQUE,
					message = "La balise <title> est absente ou vide."
				)
			)
			title.length < 30 -> listOf(
				Finding(
					rule = "TITLE_TOO_SHORT",
					severity = Severity.MOYEN,
					message = "Le titre fait ${title.length} caractères, en dessous des 30 recommandés."
				)
			)
			title.length > 60 -> listOf(
				Finding(
					rule = "TITLE_TOO_LONG",
					severity = Severity.MOYEN,
					message = "Le titre fait ${title.length} caractères, au-dessus des 60 recommandés."
				)
			)
			else -> emptyList()
		}
	}

}
