package com.yowyob.swagger_marketplace.controllers;

import com.yowyob.swagger_marketplace.dtos.request.OrderStatusUpdateRequestDTO;
import com.yowyob.swagger_marketplace.dtos.request.PaymentStatusUpdateRequestDTO;
import com.yowyob.swagger_marketplace.dtos.response.OrderResponseDTO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientResponseException;

import java.util.List;
import java.util.UUID;

@RestController
@CrossOrigin
@RequestMapping("/redirect-orders")
@Tag(name = "Order", description = "gestion des commandes")
public class OrderController {

    @Autowired
    private WebClient backendWebClient; // WebClient pour effectuer des appels HTTP vers un autre service

    // Redirection pour créer une commande depuis le panier
    @Operation(
            summary = "Créer une commande à partir du panier",
            description = "Redirige la requête vers le service de création de commande à partir des articles du panier."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Commande créée avec succès",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = OrderResponseDTO.class))
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Requête invalide (ex. panier vide ou erreur lors de la création)",
                    content = @Content
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "Erreur du serveur distant",
                    content = @Content
            )
    })
    @PostMapping("/checkout")
    public ResponseEntity<OrderResponseDTO> redirectCreateOrder(@RequestHeader("User-Id") UUID userId) {
        try {
            // Redirection vers le service externe pour créer la commande
            OrderResponseDTO response = backendWebClient.post()
                    .uri("/api/orders/checkout")
                    .header("User-Id", userId.toString()) // Ajoute l'ID de l'utilisateur dans les headers
                    .retrieve()
                    .bodyToMono(OrderResponseDTO.class)
                    .block(); // Attendre la réponse

            return ResponseEntity.ok(response);
        } catch (WebClientResponseException e) {
            return ResponseEntity.status(e.getStatusCode()).body(null);
        }
    }

    // Redirection pour obtenir une commande par ID
    @Operation(
            summary = "Récupérer une commande par ID",
            description = "obtenir une commande par son ID."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Commande récupérée avec succès",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = OrderResponseDTO.class))
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Commande non trouvée",
                    content = @Content
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "Erreur du serveur distant",
                    content = @Content
            )
    })
    @GetMapping("/{orderId}")
    public ResponseEntity<OrderResponseDTO> redirectGetOrder(@PathVariable UUID orderId) {
        try {
            // Redirection vers le service externe pour obtenir la commande
            OrderResponseDTO response = backendWebClient.get()
                    .uri("/api/orders/{orderId}", orderId)
                    .retrieve()
                    .bodyToMono(OrderResponseDTO.class)
                    .block(); // Attendre la réponse

            return ResponseEntity.ok(response);
        } catch (WebClientResponseException e) {
            return ResponseEntity.status(e.getStatusCode()).body(null);
        }
    }

    // Redirection pour mettre à jour le statut d'une commande
    @Operation(
            summary = "mettre à jour le statut d'une commande",
            description = "mettre à jour le statut d'une commande."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Statut de la commande mis à jour avec succès",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = OrderResponseDTO.class))
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Requête invalide",
                    content = @Content
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "Erreur du serveur distant",
                    content = @Content
            )
    })
    @PutMapping("/{orderId}/status")
    public ResponseEntity<OrderResponseDTO> redirectUpdateOrderStatus(
            @PathVariable UUID orderId,
            @RequestBody OrderStatusUpdateRequestDTO request) {
        try {
            // Redirection vers le service externe pour mettre à jour le statut de la commande
            OrderResponseDTO response = backendWebClient.put()
                    .uri("/api/orders/{orderId}/status", orderId)
                    .bodyValue(request)
                    .retrieve()
                    .bodyToMono(OrderResponseDTO.class)
                    .block(); // Attendre la réponse

            return ResponseEntity.ok(response);
        } catch (WebClientResponseException e) {
            return ResponseEntity.status(e.getStatusCode()).body(null);
        }
    }

    // Redirection pour annuler une commande
    @Operation(
            summary = "annuler une commande",
            description = "pour annuler une commande."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Commande annulée avec succès",
                    content = @Content
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Commande non trouvée",
                    content = @Content
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "Erreur du serveur distant",
                    content = @Content
            )
    })
    @PostMapping("/{orderId}/cancel")
    public ResponseEntity<Void> redirectCancelOrder(@PathVariable UUID orderId) {
        try {
            // Redirection vers le service externe pour annuler la commande
            backendWebClient.post()
                    .uri("/api/orders/{orderId}/cancel", orderId)
                    .retrieve()
                    .bodyToMono(Void.class)
                    .block(); // Attendre la réponse

            return ResponseEntity.ok().build();
        } catch (WebClientResponseException e) {
            return ResponseEntity.status(e.getStatusCode()).body(null);
        }
    }
}
