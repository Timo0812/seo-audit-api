package com.digiglane.seoaudit.model

enum class Severity {
	CRITIQUE,
	IMPORTANT,
	MOYEN
}

data class Finding(
	val rule: String,
	val severity: Severity,
	val message: String
)

data class AuditReport(
	val url: String,
	val score: Int,
	val findings: List<Finding>
)

data class AuditRequest(
	val url: String
)
