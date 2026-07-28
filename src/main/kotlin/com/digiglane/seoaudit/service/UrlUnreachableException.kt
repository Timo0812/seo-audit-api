package com.digiglane.seoaudit.service

class UrlUnreachableException(url: String, cause: Throwable) :
	RuntimeException("Impossible de récupérer la page à l'URL : $url", cause)
