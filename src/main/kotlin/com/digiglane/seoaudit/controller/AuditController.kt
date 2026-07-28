package com.digiglane.seoaudit.controller

import com.digiglane.seoaudit.model.AuditReport
import com.digiglane.seoaudit.model.AuditRequest
import com.digiglane.seoaudit.service.AuditService
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RestController

@RestController
class AuditController(private val auditService: AuditService) {

	@PostMapping("/audit")
	fun audit(@RequestBody request: AuditRequest): AuditReport {
		return auditService.audit(request.url)
	}

}
