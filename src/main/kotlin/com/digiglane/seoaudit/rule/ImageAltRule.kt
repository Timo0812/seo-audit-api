package com.digiglane.seoaudit.rule

import com.digiglane.seoaudit.model.Finding
import com.digiglane.seoaudit.model.Severity
import org.jsoup.nodes.Document
import org.springframework.stereotype.Component

@Component
class ImageAltRule : SeoRule {

	override fun evaluate(document: Document): List<Finding> {
		val images = document.select("img")
		val missingAltCount = images.count { it.attr("alt").isBlank() }

		if (missingAltCount == 0) {
			return emptyList()
		}

		return listOf(
			Finding(
				rule = "IMAGES_MISSING_ALT",
				severity = Severity.IMPORTANT,
				message = "$missingAltCount image(s) sans attribut alt (ou vide) sur ${images.size} au total."
			)
		)
	}

}
