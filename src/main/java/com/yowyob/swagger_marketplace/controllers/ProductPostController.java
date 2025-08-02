package com.yowyob.swagger_marketplace.controllers;


import com.yowyob.swagger_marketplace.models.ProductPostRequest;
import com.yowyob.swagger_marketplace.models.ProductPostResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientResponseException;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@CrossOrigin
@RequestMapping("/product_post-client")
@Tag(name = "ProductPost", description = "ProductPost management APIs")
public class ProductPostController {

    @Autowired
    private WebClient backendWebClient;

    /**
     * Créer une ressource ProductPost
     */
    @PostMapping("/create")
    @Operation(summary = "Créer un produit",
            description = "Crée une nouvelle ressource product_post")
    @ApiResponse(responseCode = "201", description = "ProductPost créé avec succès",
            content = @Content(mediaType = "application/json", schema = @Schema(implementation = ProductPostResponse.class)))
    @ApiResponse(responseCode = "400", description = "Requête invalide",
            content = @Content)
    public ResponseEntity<ProductPostResponse> createProductPost(@RequestBody ProductPostRequest request) {
        try {
            ProductPostResponse response = backendWebClient.post()
                    .uri("/api/v1/ressource-management/product_post/create")
                    .bodyValue(request)
                    .retrieve()
                    .bodyToMono(ProductPostResponse.class)
                    .block(); // BLOQUANT

            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        } catch (WebClientResponseException e) {
            return ResponseEntity.status(e.getStatusCode()).body(null);
        }
    }

    /**
     * Récupérer une ressource ProductPost par ID
     */
    @GetMapping("/{id}")
    @Operation(summary = "Obtenir un produit",
            description = "Récupère une ressource product_post par ID")
    @ApiResponse(responseCode = "200", description = "ProductPost récupéré avec succès",
            content = @Content(mediaType = "application/json", schema = @Schema(implementation = ProductPostResponse.class)))
    @ApiResponse(responseCode = "404", description = "Produit non trouvé",
            content = @Content)
    public ResponseEntity<ProductPostResponse> getProductPostById(@PathVariable UUID id) {
        try {
            ProductPostResponse response = backendWebClient.get()
                    .uri("/api/v1/ressource-management/product_post/{id}", id)
                    .retrieve()
                    .bodyToMono(ProductPostResponse.class)
                    .block(); // BLOQUANT

            return ResponseEntity.ok(response);
        } catch (WebClientResponseException e) {
            return ResponseEntity.status(e.getStatusCode()).body(null);
        }
    }

    /**
     * Récupérer toutes les ressources ProductPost
     */
    @GetMapping
    @Operation(summary = "Obtenir toutes les ressources",
            description = "Récupère toutes les ressources product_post")
    @ApiResponse(responseCode = "200", description = "ProductPosts récupérés avec succès",
            content = @Content(mediaType = "application/json", schema = @Schema(implementation = ProductPostResponse.class)))
    @ApiResponse(responseCode = "400", description = "Requête invalide",
            content = @Content)
    public ResponseEntity<List<ProductPostResponse>> getAllProductPosts(
            @RequestParam(required = false) UUID marchandId,
            @RequestParam(required = false) UUID variationId,
            @RequestParam(required = false) UUID categorieId) {
        try {
            List<ProductPostResponse> responses = backendWebClient.get()
                    .uri(uriBuilder -> uriBuilder.path("/api/v1/ressource-management/product_post")
                            .queryParamIfPresent("marchandId", Optional.ofNullable(marchandId))
                            .queryParamIfPresent("variationId", Optional.ofNullable(variationId))
                            .queryParamIfPresent("categorieId", Optional.ofNullable(categorieId))
                            .build())
                    .retrieve()
                    .bodyToFlux(ProductPostResponse.class)
                    .collectList()
                    .block(); // BLOQUANT

            return ResponseEntity.ok(responses);
        } catch (WebClientResponseException e) {
            return ResponseEntity.status(e.getStatusCode()).body(null);
        }
    }

    /**
     * Mettre à jour une ressource ProductPost
     */
    @PutMapping("/update/{id}")
    @Operation(summary = "Mettre à jour un produit",
            description = "Met à jour une ressource product_post")
    @ApiResponse(responseCode = "200", description = "ProductPost mis à jour avec succès",
            content = @Content(mediaType = "application/json", schema = @Schema(implementation = ProductPostResponse.class)))
    @ApiResponse(responseCode = "400", description = "Requête invalide",
            content = @Content)
    public ResponseEntity<ProductPostResponse> updateProductPost(
            @PathVariable UUID id, @RequestBody ProductPostRequest request) {
        try {
            ProductPostResponse response = backendWebClient.put()
                    .uri("/api/v1/ressource-management/product_post/update/{id}", id)
                    .bodyValue(request)
                    .retrieve()
                    .bodyToMono(ProductPostResponse.class)
                    .block(); // BLOQUANT

            return ResponseEntity.ok(response);
        } catch (WebClientResponseException e) {
            return ResponseEntity.status(e.getStatusCode()).body(null);
        }
    }

    /**
     * Supprimer une ressource ProductPost
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "Supprimer un produit",
            description = "Supprime une ressource product_post")
    @ApiResponse(responseCode = "200", description = "ProductPost supprimé avec succès",
            content = @Content)
    @ApiResponse(responseCode = "404", description = "ProductPost non trouvé",
            content = @Content)
    public ResponseEntity<String> deleteProductPost(@PathVariable UUID id) {
        try {
            String response = backendWebClient.delete()
                    .uri("/api/v1/ressource-management/product_post/delete/{id}", id)
                    .retrieve()
                    .bodyToMono(String.class)
                    .block(); // BLOQUANT

            return ResponseEntity.ok(response);
        } catch (WebClientResponseException e) {
            return ResponseEntity.status(e.getStatusCode()).body(null);
        }
    }
}
