
package com.digiglane.seoaudit.rule

import com.digiglane.seoaudit.model.Finding
import com.digiglane.seoaudit.model.Severity
import org.jsoup.nodes.Document
import org.springframework.stereotype.Component

@Component
class MetaDescriptionRule : SeoRule {

    override fun evaluate(document: Document): List<Finding> {
        val description = document.select("meta[name=description]").first()?.attr("content")?.trim()

        return when {
            description.isNullOrEmpty() -> listOf(
                Finding(
                    rule = "META_DESCRIPTION_MISSING",
                    severity = Severity.CRITIQUE,
                    message = "La meta-description est absente ou vide."
                )
            )
            description.length < 120 -> listOf(
                Finding(
                    rule = "META_DESCRIPTION_TOO_SHORT",
                    severity = Severity.MOYEN,
                    message = "La meta-description fait ${description.length} caractères, en dessous des 120 recommandés."
                )
            )
            description.length > 160 -> listOf(
                Finding(
                    rule = "META_DESCRIPTION_TOO_LONG",
                    severity = Severity.MOYEN,
                    message = "La meta-description fait ${description.length} caractères, au-dessus des 160 recommandés."
                )
            )
            else -> emptyList()
        }
    }

}