package com.digiglane.seoaudit.rule

import com.digiglane.seoaudit.model.Finding
import org.jsoup.nodes.Document

interface SeoRule {
	fun evaluate(document: Document): List<Finding>
}
