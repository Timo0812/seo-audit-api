package com.digiglane.seoaudit.config

import org.springframework.beans.factory.annotation.Value
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.context.annotation.Profile
import org.springframework.security.config.annotation.web.builders.HttpSecurity
import org.springframework.security.core.userdetails.User
import org.springframework.security.core.userdetails.UserDetailsService
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder
import org.springframework.security.crypto.password.PasswordEncoder
import org.springframework.security.provisioning.InMemoryUserDetailsManager
import org.springframework.security.web.SecurityFilterChain

// Ouvert par défaut (usage local) ; activer SPRING_PROFILES_ACTIVE=secured pour exiger Basic Auth.
@Configuration
class SecurityConfig {

	@Bean
	@Profile("secured")
	fun passwordEncoder(): PasswordEncoder = BCryptPasswordEncoder()

	@Bean
	@Profile("secured")
	fun userDetailsService(
		passwordEncoder: PasswordEncoder,
		@Value("\${audit.security.username}") username: String,
		@Value("\${audit.security.password}") password: String
	): UserDetailsService {
		val user = User.withUsername(username)
			.password(passwordEncoder.encode(password))
			.roles("USER")
			.build()

		return InMemoryUserDetailsManager(user)
	}

	@Bean
	@Profile("secured")
	fun securedFilterChain(http: HttpSecurity): SecurityFilterChain {
		http
			.authorizeHttpRequests { it.anyRequest().authenticated() }
			.httpBasic { }
			.csrf { it.disable() }

		return http.build()
	}

	@Bean
	@Profile("!secured")
	fun openFilterChain(http: HttpSecurity): SecurityFilterChain {
		http
			.authorizeHttpRequests { it.anyRequest().permitAll() }
			.csrf { it.disable() }

		return http.build()
	}

}
