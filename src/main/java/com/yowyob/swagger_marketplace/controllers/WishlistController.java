package com.yowyob.swagger_marketplace.controllers;

import com.yowyob.swagger_marketplace.dtos.request.WishlistItemRequestDTO;
import com.yowyob.swagger_marketplace.dtos.response.WishlistResponseDTO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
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
@RequestMapping("/wishlist")
@Tag(name = "Wishlist ", description = "Wishlist  management APIs")
public class WishlistController {

    @Autowired
    private WebClient backendWebClient;

    /**
     * Récupérer la wishlist de l'utilisateur ()
     */
    @GetMapping
    @Operation(
            summary = "Get user's wishlist ()",
            description = "retrieval or creation of the user's wishlist from the backend service",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Wishlist retrieved successfully",
                            content = @Content(schema = @Schema(implementation = WishlistResponseDTO.class)))
            }
    )
    public Mono<ResponseEntity<WishlistResponseDTO>> getWishlist(
            @Parameter(description = "User identifier", required = true)
            @RequestHeader("User-Id") UUID userId) {

        return backendWebClient.get()
                .uri("/api/wishlist")
                .header("User-Id", userId.toString())
                .retrieve()
                .toEntity(WishlistResponseDTO.class);
    }

    /**
     * Ajouter un produit à la wishlist ()
     */
    @PostMapping("/items")
    @Operation(
            summary = "Add item to wishlist ()",
            description = "adding an item to the user's wishlist",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Item added successfully",
                            content = @Content(schema = @Schema(implementation = WishlistResponseDTO.class)))
            }
    )
    public Mono<ResponseEntity<WishlistResponseDTO>> addToWishlist(
            @Parameter(description = "User identifier", required = true)
            @RequestHeader("User-Id") UUID userId,

            @Parameter(description = "Wishlist item request", required = true)
            @RequestBody WishlistItemRequestDTO request) {

        return backendWebClient.post()
                .uri("/api/wishlist/items")
                .header("User-Id", userId.toString())
                .bodyValue(request)
                .retrieve()
                .toEntity(WishlistResponseDTO.class);
    }

    /**
     * Supprimer un produit de la wishlist ()
     */
    @DeleteMapping("/items/{productId}")
    @Operation(
            summary = "Remove item from wishlist ()",
            description = "removing an item from the user's wishlist",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Item removed successfully",
                            content = @Content(schema = @Schema(implementation = WishlistResponseDTO.class)))
            }
    )
    public Mono<ResponseEntity<WishlistResponseDTO>> removeFromWishlist(
            @Parameter(description = "User identifier", required = true)
            @RequestHeader("User-Id") UUID userId,

            @Parameter(description = "Product identifier to remove", required = true)
            @PathVariable UUID productId) {

        return backendWebClient.delete()
                .uri("/api/wishlist/items/{productId}", productId)
                .header("User-Id", userId.toString())
                .retrieve()
                .toEntity(WishlistResponseDTO.class);
    }

    /**
     * Vérifier si un produit est dans la wishlist ()
     */
    @GetMapping("/items/{productId}/check")
    @Operation(
            summary = "Check if product is in wishlist ()",
            description = "checking if a specific product is in the user's wishlist",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Check completed successfully",
                            content = @Content(schema = @Schema(implementation = Boolean.class)))
            }
    )
    public Mono<ResponseEntity<Boolean>> isProductInWishlist(
            @Parameter(description = "User identifier", required = true)
            @RequestHeader("User-Id") UUID userId,

            @Parameter(description = "Product identifier to check", required = true)
            @PathVariable UUID productId) {

        return backendWebClient.get()
                .uri("/api/wishlist/items/{productId}/check", productId)
                .header("User-Id", userId.toString())
                .retrieve()
                .toEntity(Boolean.class);
    }
}
