package com.digiglane.seoaudit.controller

import com.digiglane.seoaudit.service.UrlUnreachableException
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.http.converter.HttpMessageNotReadableException
import org.springframework.web.bind.annotation.ExceptionHandler
import org.springframework.web.bind.annotation.RestControllerAdvice

data class ErrorResponse(
	val error: String,
	val message: String
)

@RestControllerAdvice
class ApiExceptionHandler {

	@ExceptionHandler(IllegalArgumentException::class)
	fun handleInvalidUrl(ex: IllegalArgumentException): ResponseEntity<ErrorResponse> {
		return ResponseEntity
			.status(HttpStatus.BAD_REQUEST)
			.body(ErrorResponse(error = "URL_INVALID", message = ex.message ?: "URL invalide."))
	}

	@ExceptionHandler(HttpMessageNotReadableException::class)
	fun handleMalformedBody(ex: HttpMessageNotReadableException): ResponseEntity<ErrorResponse> {
		return ResponseEntity
			.status(HttpStatus.BAD_REQUEST)
			.body(ErrorResponse(error = "REQUEST_BODY_INVALID", message = "Corps de la requête invalide : le champ 'url' est requis."))
	}

	@ExceptionHandler(UrlUnreachableException::class)
	fun handleUnreachableUrl(ex: UrlUnreachableException): ResponseEntity<ErrorResponse> {
		return ResponseEntity
			.status(HttpStatus.BAD_GATEWAY)
			.body(ErrorResponse(error = "URL_UNREACHABLE", message = ex.message ?: "Site injoignable."))
	}

}
