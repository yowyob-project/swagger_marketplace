package com.yowyob.swagger_marketplace.controllers;

import com.yowyob.swagger_marketplace.dtos.request.CartItemRequestDTO;
import com.yowyob.swagger_marketplace.dtos.response.CartResponseDTO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.util.UUID;

@RestController
@CrossOrigin
@RequestMapping("/cart")
@Tag(name = "Cart", description = "API redirecting to backend Cart service")
public class CartController {

    @Autowired
    private WebClient backendWebClient;

    @GetMapping
    @Operation(
            summary = "Get user's cart ()",
            description = "retrieval of the cart from the backend service",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Cart retrieved successfully",
                            content = @Content(schema = @Schema(implementation = CartResponseDTO.class))),
                    @ApiResponse(responseCode = "404", description = "Cart not found")
            }
    )
    public Mono<ResponseEntity<CartResponseDTO>> getCart(
            @Parameter(description = "User identifier", required = true)
            @RequestHeader("User-Id") UUID userId) {

        return backendWebClient.get()
                .uri("/api/cart")
                .header("User-Id", userId.toString())
                .retrieve()
                .toEntity(CartResponseDTO.class);
    }

    @PostMapping("/items")
    @Operation(
            summary = "Add item to cart ()",
            description = "the addition of an item to the cart in the backend service",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Item added to cart successfully"),
                    @ApiResponse(responseCode = "400", description = "Invalid request")
            }
    )
    public Mono<ResponseEntity<CartResponseDTO>> addToCart(
            @Parameter(description = "User identifier", required = true)
            @RequestHeader("User-Id") UUID userId,

            @Parameter(description = "Cart item request", required = true)
            @Valid @RequestBody CartItemRequestDTO itemDTO) {

        return backendWebClient.post()
                .uri("/api/cart/items")
                .header("User-Id", userId.toString())
                .bodyValue(itemDTO)
                .retrieve()
                .toEntity(CartResponseDTO.class);
    }

    @DeleteMapping("/items/{productId}")
    @Operation(
            summary = "Remove item from cart ()",
            description = "removal of an item from the cart in the backend service",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Item removed successfully"),
                    @ApiResponse(responseCode = "404", description = "Item not found")
            }
    )
    public Mono<ResponseEntity<Void>> removeFromCart(
            @Parameter(description = "User identifier", required = true)
            @RequestHeader("User-Id") UUID userId,

            @Parameter(description = "Product ID of the item to remove", required = true)
            @PathVariable UUID productId) {

        return backendWebClient.delete()
                .uri("/api/cart/items/{productId}", productId)
                .header("User-Id", userId.toString())
                .retrieve()
                .toBodilessEntity();
    }

    @DeleteMapping("/clear")
    @Operation(
            summary = "Clear cart ()",
            description = "clearing the cart in the backend service",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Cart cleared successfully"),
                    @ApiResponse(responseCode = "404", description = "Cart not found")
            }
    )
    public Mono<ResponseEntity<Void>> clearCart(
            @Parameter(description = "User identifier", required = true)
            @RequestHeader("User-Id") UUID userId) {

        return backendWebClient.delete()
                .uri("/api/cart/clear")
                .header("User-Id", userId.toString())
                .retrieve()
                .toBodilessEntity();
    }
}

