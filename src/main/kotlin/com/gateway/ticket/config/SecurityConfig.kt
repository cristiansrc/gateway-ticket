package com.gateway.ticket.config

import org.springframework.beans.factory.annotation.Value
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.http.HttpMethod
import org.springframework.security.authentication.AbstractAuthenticationToken
import org.springframework.security.config.annotation.web.reactive.EnableWebFluxSecurity
import org.springframework.security.config.web.server.ServerHttpSecurity
import org.springframework.security.core.GrantedAuthority
import org.springframework.security.core.authority.SimpleGrantedAuthority
import org.springframework.security.oauth2.jwt.Jwt
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken
import org.springframework.security.web.server.SecurityWebFilterChain
import org.springframework.web.cors.CorsConfiguration
import org.springframework.web.cors.reactive.CorsConfigurationSource
import org.springframework.web.cors.reactive.UrlBasedCorsConfigurationSource
import reactor.core.publisher.Mono

@Configuration
@EnableWebFluxSecurity
class SecurityConfig {

    @Bean
    fun securityWebFilterChain(
        http: ServerHttpSecurity,
        corsConfigurationSource: CorsConfigurationSource
    ): SecurityWebFilterChain {
        return http
            .csrf { it.disable() }
            .cors { it.configurationSource(corsConfigurationSource) }
            .authorizeExchange { exchanges ->
                exchanges
                    // Rutas publicas: autenticacion y registro
                    .pathMatchers("/v1/ms-ticket-user/auth/**").permitAll()

                    // Rutas publicas: catalogo de eventos
                    .pathMatchers(HttpMethod.GET, "/v1/ms-ticket-management/events").permitAll()
                    .pathMatchers(HttpMethod.GET, "/v1/ms-ticket-management/events/**").permitAll()

                    // Rutas publicas: Swagger / OpenAPI docs
                    .pathMatchers(
                        "/v1/ms-ticket-user/api-docs/**",
                        "/v1/ms-ticket-user/swagger-ui/**",
                        "/v1/ms-ticket-user/swagger-ui.html",
                        "/v1/ms-ticket-management/api-docs/**",
                        "/v1/ms-ticket-management/swagger-ui/**",
                        "/v1/ms-ticket-management/swagger-ui.html",
                        "/v1/ms-ticket-payment/api-docs/**",
                        "/v1/ms-ticket-payment/swagger-ui/**",
                        "/v1/ms-ticket-payment/swagger-ui.html",
                        "/v1/ms-ticket-cripto/api-docs/**",
                        "/v1/ms-ticket-cripto/swagger-ui/**",
                        "/v1/ms-ticket-cripto/swagger-ui.html"
                    ).permitAll()

                    // Todas las demas rutas requieren autenticacion
                    .anyExchange().authenticated()
            }
            .oauth2ResourceServer { oauth ->
                oauth.jwt { jwt ->
                    jwt.jwtAuthenticationConverter(jwtAuthenticationConverter())
                }
            }
            .build()
    }

    @Bean
    fun corsConfigurationSource(
        @Value("\${app.cors.allowed-origin-patterns:http://localhost:*}") allowedOriginPatterns: List<String>,
        @Value("\${app.cors.allowed-methods:GET,POST,PUT,PATCH,DELETE,OPTIONS}") allowedMethods: List<String>,
        @Value("\${app.cors.allowed-headers:*}") allowedHeaders: List<String>,
        @Value("\${app.cors.exposed-headers:Authorization,Content-Disposition}") exposedHeaders: List<String>,
        @Value("\${app.cors.allow-credentials:true}") allowCredentials: Boolean,
        @Value("\${app.cors.max-age-seconds:3600}") maxAgeSeconds: Long
    ): CorsConfigurationSource {
        val configuration = CorsConfiguration().apply {
            this.allowedOriginPatterns = allowedOriginPatterns
            this.allowedMethods = allowedMethods
            this.allowedHeaders = allowedHeaders
            this.exposedHeaders = exposedHeaders
            this.allowCredentials = allowCredentials
            this.maxAge = maxAgeSeconds
        }

        val source = UrlBasedCorsConfigurationSource()
        source.registerCorsConfiguration("/**", configuration)
        return source
    }

    private fun jwtAuthenticationConverter(): (Jwt) -> Mono<AbstractAuthenticationToken> {
        return { jwt ->
            val roles: Collection<GrantedAuthority> = (jwt.getClaimAsStringList("roles") ?: emptyList())
                .map { role -> SimpleGrantedAuthority("ROLE_$role") }
            Mono.just(JwtAuthenticationToken(jwt, roles) as AbstractAuthenticationToken)
        }
    }
}
