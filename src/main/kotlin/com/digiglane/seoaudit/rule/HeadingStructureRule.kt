package com.digiglane.seoaudit.rule

import com.digiglane.seoaudit.model.Finding
import com.digiglane.seoaudit.model.Severity
import org.jsoup.nodes.Document
import org.springframework.stereotype.Component

@Component
class HeadingStructureRule : SeoRule {

	override fun evaluate(document: Document): List<Finding> {
		val findings = mutableListOf<Finding>()

		val h1Count = document.select("h1").size
		when {
			h1Count == 0 -> findings.add(
				Finding(
					rule = "H1_MISSING",
					severity = Severity.CRITIQUE,
					message = "Aucune balise <h1> trouvée sur la page."
				)
			)
			h1Count > 1 -> findings.add(
				Finding(
					rule = "H1_MULTIPLE",
					severity = Severity.IMPORTANT,
					message = "$h1Count balises <h1> trouvées, il ne devrait y en avoir qu'une seule."
				)
			)
		}

		val headingLevels = document.select("h1, h2, h3, h4, h5, h6")
			.map { it.tagName().removePrefix("h").toInt() }

		val hasSkip = headingLevels.zipWithNext().any { (previous, next) -> next - previous > 1 }
		if (hasSkip) {
			findings.add(
				Finding(
					rule = "HEADING_HIERARCHY_SKIP",
					severity = Severity.IMPORTANT,
					message = "La hiérarchie des titres saute un niveau (ex: un <h3> juste après un <h1>, sans <h2>)."
				)
			)
		}

		return findings
	}

}
