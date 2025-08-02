package com.yowyob.swagger_marketplace.controllers;

import com.yowyob.swagger_marketplace.dtos.request.ReviewCreateRequestDTO;
import com.yowyob.swagger_marketplace.dtos.response.ReviewResponseDTO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.util.List;
import java.util.UUID;

@RestController
@CrossOrigin
@RequestMapping("/reviews")
@Tag(name = "Reviews", description = "Review management APIs")
public class ReviewController {

    @Autowired
    private WebClient backendWebClient;

    /**
     * Créer un avis pour un produit ()
     */
    @PostMapping("/products/{productId}")
    @Operation(
            summary = "Create review ()",
            description = "the creation of a review for a product to the backend service",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Review created successfully",
                            content = @Content(schema = @Schema(implementation = ReviewResponseDTO.class))),
                    @ApiResponse(responseCode = "400", description = "Invalid input")
            }
    )
    public Mono<ResponseEntity<ReviewResponseDTO>> createReview(
            @Parameter(description = "User identifier", required = true)
            @RequestHeader("User-Id") UUID userId,

            @Parameter(description = "Product identifier", required = true)
            @PathVariable UUID productId,

            @Parameter(description = "Review creation request payload", required = true)
            @RequestBody ReviewCreateRequestDTO request) {

        return backendWebClient.post()
                .uri("/api/reviews/products/{productId}", productId)
                .header("User-Id", userId.toString())
                .bodyValue(request)
                .retrieve()
                .toEntity(ReviewResponseDTO.class);
    }

    /**
     * Récupérer un avis par ID ()
     */
    @GetMapping("/{reviewId}")
    @Operation(
            summary = "Get review by ID ()",
            description = "retrieval of a review by its ID from the backend service",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Review retrieved successfully",
                            content = @Content(schema = @Schema(implementation = ReviewResponseDTO.class))),
                    @ApiResponse(responseCode = "404", description = "Review not found")
            }
    )
    public Mono<ResponseEntity<ReviewResponseDTO>> getReview(
            @Parameter(description = "ID of the review to retrieve", required = true)
            @PathVariable UUID reviewId) {

        return backendWebClient.get()
                .uri("/api/reviews/{reviewId}", reviewId)
                .retrieve()
                .toEntity(ReviewResponseDTO.class);
    }

    /**
     * Récupérer tous les avis pour un produit ()
     */
    @GetMapping("/products/{productId}")
    @Operation(
            summary = "Get product reviews ()",
            description = "retrieval of all reviews for a product from the backend service",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Reviews retrieved successfully",
                            content = @Content(array = @ArraySchema(schema = @Schema(implementation = ReviewResponseDTO.class))))
            }
    )
    public Mono<ResponseEntity<List<ReviewResponseDTO>>> getProductReviews(
            @Parameter(description = "Product identifier", required = true)
            @PathVariable UUID productId) {

        return backendWebClient.get()
                .uri("/api/reviews/products/{productId}", productId)
                .retrieve()
                .toEntityList(ReviewResponseDTO.class);
    }

    /**
     * Récupérer tous les avis pour un utilisateur ()
     */
    @GetMapping("/users/{userId}")
    @Operation(
            summary = "Get user reviews ()",
            description = "retrieval of all reviews by a user from the backend service",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Reviews retrieved successfully",
                            content = @Content(array = @ArraySchema(schema = @Schema(implementation = ReviewResponseDTO.class))))
            }
    )
    public Mono<ResponseEntity<List<ReviewResponseDTO>>> getUserReviews(
            @Parameter(description = "User identifier", required = true)
            @PathVariable UUID userId) {

        return backendWebClient.get()
                .uri("/api/reviews/users/{userId}", userId)
                .retrieve()
                .toEntityList(ReviewResponseDTO.class);
    }

    /**
     * Mettre à jour un avis ()
     */
    @PutMapping("/{reviewId}")
    @Operation(
            summary = "Update review ()",
            description = "the update of a review in the backend service",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Review updated successfully",
                            content = @Content(schema = @Schema(implementation = ReviewResponseDTO.class))),
                    @ApiResponse(responseCode = "404", description = "Review not found"),
                    @ApiResponse(responseCode = "400", description = "Invalid input")
            }
    )
    public Mono<ResponseEntity<ReviewResponseDTO>> updateReview(
            @Parameter(description = "ID of the review to update", required = true)
            @PathVariable UUID reviewId,

            @Parameter(description = "Review update request payload", required = true)
            @RequestBody ReviewCreateRequestDTO request) {

        return backendWebClient.put()
                .uri("/api/reviews/{reviewId}", reviewId)
                .bodyValue(request)
                .retrieve()
                .toEntity(ReviewResponseDTO.class);
    }

    /**
     * Supprimer un avis ()
     */
    @DeleteMapping("/{reviewId}")
    @Operation(
            summary = "Delete review ()",
            description = "deletion of a review in the backend service",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Review deleted successfully"),
                    @ApiResponse(responseCode = "404", description = "Review not found")
            }
    )
    public Mono<ResponseEntity<Void>> deleteReview(
            @Parameter(description = "ID of the review to delete", required = true)
            @PathVariable UUID reviewId) {

        return backendWebClient.delete()
                .uri("/api/reviews/{reviewId}", reviewId)
                .retrieve()
                .toBodilessEntity();
    }

    /**
     * Vérifier un avis ()
     */
    @PutMapping("/{reviewId}/verify")
    @Operation(
            summary = "Verify review ()",
            description = "setting a review as verified in the backend service",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Review verified successfully",
                            content = @Content(schema = @Schema(implementation = ReviewResponseDTO.class))),
                    @ApiResponse(responseCode = "404", description = "Review not found")
            }
    )
    public Mono<ResponseEntity<ReviewResponseDTO>> verifyReview(
            @Parameter(description = "ID of the review to verify", required = true)
            @PathVariable UUID reviewId) {

        return backendWebClient.put()
                .uri("/api/reviews/{reviewId}/verify", reviewId)
                .retrieve()
                .toEntity(ReviewResponseDTO.class);
    }
}
