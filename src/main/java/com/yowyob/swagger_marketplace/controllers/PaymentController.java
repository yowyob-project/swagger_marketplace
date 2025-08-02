package com.yowyob.swagger_marketplace.controllers;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.util.UUID;

@RestController
@CrossOrigin
@RequestMapping("/payment-client")
@Tag(name = "Payment", description = "Payment management APIs")
public class PaymentController {

    @Autowired
    private WebClient backendWebClient;

    /**
     * Demander un paiement (Redirection)
     */
    @PostMapping("/payin")
    @Operation(
            summary = "Payin an order (proxy)",
            description = "payment request for an order",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Payment request started successfully"),
                    @ApiResponse(responseCode = "500", description = "Payment request failed")
            }
    )
    public Mono<ResponseEntity<Object>> createPaymentRequest(
            @Parameter(description = "Payment request details", required = true)
            @RequestBody Object request) {

        return backendWebClient.post()
                .uri("/payin")
                .bodyValue(request)
                .retrieve()
                .toEntity(Object.class); // Réponse générique, tu peux adapter avec une DTO spécifique
    }

    /**
     * Demander un paiement pour une commande spécifique d'un utilisateur (Redirection)
     */
    @PostMapping("/payin/{userId}/{orderId}/{userNumber}")
    @Operation(
            summary = "Payin an order for a specific user (proxy)",
            description = "payment request for a specific user and order",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Payment request started successfully"),
                    @ApiResponse(responseCode = "500", description = "Payment request failed")
            }
    )
    public Mono<ResponseEntity<Object>> createPaymentRequestByUserId(
            @Parameter(description = "User identifier", required = true)
            @PathVariable String userId,

            @Parameter(description = "Order identifier", required = true)
            @PathVariable UUID orderId,

            @Parameter(description = "User phone number", required = true)
            @PathVariable String userNumber,

            @Parameter(description = "Payment request details", required = true)
            @RequestBody Object request) {

        return backendWebClient.post()
                .uri("/payin/{userId}/{orderId}/{userNumber}", userId, orderId, userNumber)
                .bodyValue(request)
                .retrieve()
                .toEntity(Object.class); // Réponse générique, tu peux adapter avec une DTO spécifique
    }

    /**
     * Vérifier le statut du paiement d'une commande (Redirection)
     */
    @GetMapping("/transactions/{transactionCode}/status")
    @Operation(
            summary = "Get payment status (proxy)",
            description = "retrieval of payment status for a transaction",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Payment status retrieved successfully"),
                    @ApiResponse(responseCode = "404", description = "Transaction not found")
            }
    )
    public Mono<ResponseEntity<Object>> getPaymentStatus(
            @Parameter(description = "Transaction code to retrieve the status", required = true)
            @PathVariable String transactionCode) {

        return backendWebClient.get()
                .uri("/transactions/{transactionCode}/status", transactionCode)
                .retrieve()
                .toEntity(Object.class); // Réponse générique, tu peux adapter avec une DTO spécifique
    }

    /**
     * Callback pour la mise à jour de statut du paiement (Redirection)
     */
    @PostMapping("/callback")
    @Operation(
            summary = "Payment callback",
            description = "callback to update the payment status of an order",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Payment status updated successfully"),
                    @ApiResponse(responseCode = "400", description = "Bad request")
            }
    )
    public Mono<ResponseEntity<Void>> callback(
            @Parameter(description = "Payment callback details", required = true)
            @RequestBody Object request) {

        return backendWebClient.post()
                .uri("/callback")
                .bodyValue(request)
                .retrieve()
                .toBodilessEntity(); // Pas de corps dans la réponse
    }
}
