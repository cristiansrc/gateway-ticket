package com.gateway.ticket.config

import org.springframework.cloud.gateway.route.RouteLocator
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.beans.factory.annotation.Value

@Configuration
class RouteConfig {

    @Value("\${ms-ticket-user.uri:http://localhost:8380}")
    private lateinit var msTicketUserUri: String

    @Value("\${ms-ticket-management.uri:http://localhost:8280}")
    private lateinit var msTicketManagementUri: String

    @Value("\${ms-ticket-payment.uri:http://localhost:8182}")
    private lateinit var msTicketPaymentUri: String

    @Value("\${ms-ticket-cripto.uri:http://localhost:8183}")
    private lateinit var msTicketCriptoUri: String

    @Bean
    fun routeLocator(builder: RouteLocatorBuilder): RouteLocator {
        return builder.routes()
            .route("ms-ticket-user") { r ->
                r.path("/v1/ms-ticket-user/**")
                    .uri(msTicketUserUri)
            }
            .route("ms-ticket-management") { r ->
                r.path("/v1/ms-ticket-management/**")
                    .uri(msTicketManagementUri)
            }
            .route("ms-ticket-payment") { r ->
                r.path("/v1/ms-ticket-payment/**")
                    .uri(msTicketPaymentUri)
            }
            .route("ms-ticket-cripto") { r ->
                r.path("/v1/ms-ticket-cripto/**")
                    .uri(msTicketCriptoUri)
            }
            .build()
    }
}
