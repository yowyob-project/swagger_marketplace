package com.yowyob.swagger_marketplace.controllers;

import com.yowyob.swagger_marketplace.models.CategorieRequest;
import com.yowyob.swagger_marketplace.models.CategorieResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientResponseException;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

/*@RestController
@CrossOrigin
@RequiredArgsConstructor
@RequestMapping("/category-client")*/
//@Tag(name = "Category", description = "Category management APIs")
public class CategoryController {

    @Autowired
    private WebClient backendWebClient;

    // Créer une catégorie
    @PostMapping("/create")
    @Operation(
            summary = "Create a category",
            description = "Create a category for a product to be added",
            responses = {
                    @ApiResponse(responseCode = "201", description = "Category created successfully",
                            content = @Content(schema = @Schema(implementation = CategorieResponse.class))),
                    @ApiResponse(responseCode = "400", description = "Invalid input"),
                    @ApiResponse(responseCode = "500", description = "Server error")
            }
    )
    public ResponseEntity<CategorieResponse> createCategory(
            @RequestBody CategorieRequest request,
            @RequestParam UUID ownerId,
            @RequestParam UUID categorieId) {
        try {
            CategorieResponse response = backendWebClient.post()
                    .uri(uriBuilder -> uriBuilder.path("/api/v1/categorie/create")
                            .queryParamIfPresent("ownerId", Optional.ofNullable(ownerId))
                            .queryParamIfPresent("categorieId", Optional.ofNullable(categorieId))
                            .build())
                    .bodyValue(request)
                    .retrieve()
                    .bodyToMono(CategorieResponse.class)
                    .block(); // BLOQUANT

            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        } catch (WebClientResponseException e) {
            return ResponseEntity.status(e.getStatusCode()).body(null);
        }
    }

    // Récupérer une catégorie par ID
    @GetMapping("/{id}")
    @Operation(
            summary = "Get a category by ID",
            description = "Get a category by its ID from the backend service",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Category retrieved successfully",
                            content = @Content(schema = @Schema(implementation = CategorieResponse.class))),
                    @ApiResponse(responseCode = "404", description = "Category not found"),
                    @ApiResponse(responseCode = "500", description = "Server error")
            }
    )
    public ResponseEntity<CategorieResponse> getCategoryById(@PathVariable UUID id) {
        try {
            CategorieResponse response = backendWebClient.get()
                    .uri("/api/v1/categorie/{id}", id)
                    .retrieve()
                    .bodyToMono(CategorieResponse.class)
                    .block(); // BLOQUANT

            return ResponseEntity.ok(response);
        } catch (WebClientResponseException e) {
            return ResponseEntity.status(e.getStatusCode()).body(null);
        }
    }

    // Récupérer toutes les catégories
    @GetMapping
    @Operation(
            summary = "Get all categories",
            description = "Get all categories from the backend service",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Categories retrieved successfully",
                            content = @Content(schema = @Schema(implementation = CategorieResponse.class))),
                    @ApiResponse(responseCode = "404", description = "No categories found"),
                    @ApiResponse(responseCode = "500", description = "Server error")
            }
    )
    public ResponseEntity<List<CategorieResponse>> getAllCategories(
            @RequestParam(required = false) UUID ownerId,
            @RequestParam(required = false) UUID categorieId) {
        try {
            List<CategorieResponse> responses = backendWebClient.get()
                    .uri(uriBuilder -> uriBuilder.path("/api/v1/categorie")
                            .queryParamIfPresent("ownerId", Optional.ofNullable(ownerId))
                            .queryParamIfPresent("categorieId", Optional.ofNullable(categorieId))
                            .build())
                    .retrieve()
                    .bodyToFlux(CategorieResponse.class)
                    .collectList()
                    .block(); // BLOQUANT

            return ResponseEntity.ok(responses);
        } catch (WebClientResponseException e) {
            return ResponseEntity.status(e.getStatusCode()).body(null);
        }
    }

    // Mettre à jour une catégorie
    @PutMapping("/update/{id}")
    @Operation(
            summary = "Update a category by its ID",
            description = "Update a category by its ID in the backend service",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Category updated successfully",
                            content = @Content(schema = @Schema(implementation = CategorieResponse.class))),
                    @ApiResponse(responseCode = "400", description = "Invalid input"),
                    @ApiResponse(responseCode = "404", description = "Category not found"),
                    @ApiResponse(responseCode = "500", description = "Server error")
            }
    )
    public ResponseEntity<CategorieResponse> updateCategory(
            @PathVariable UUID id,
            @RequestBody CategorieRequest request,
            @RequestParam(required = false) UUID ownerId,
            @RequestParam(required = false) UUID catalogueId) {
        try {
            CategorieResponse response = backendWebClient.put()
                    .uri("/api/v1/categorie/update/{id}", id)
                    .bodyValue(request)
                    .retrieve()
                    .bodyToMono(CategorieResponse.class)
                    .block(); // BLOQUANT

            return ResponseEntity.ok(response);
        } catch (WebClientResponseException e) {
            return ResponseEntity.status(e.getStatusCode()).body(null);
        }
    }

    // Supprimer une catégorie
    @DeleteMapping("/delete/{id}")
    @Operation(
            summary = "Delete a category",
            description = "Delete a category by its ID from the backend service",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Category deleted successfully"),
                    @ApiResponse(responseCode = "404", description = "Category not found"),
                    @ApiResponse(responseCode = "500", description = "Server error")
            }
    )
    public ResponseEntity<String> deleteCategory(@PathVariable UUID id) {
        try {
            String response = backendWebClient.delete()
                    .uri("/api/v1/categorie/delete/{id}", id)
                    .retrieve()
                    .bodyToMono(String.class)
                    .block(); // BLOQUANT

            return ResponseEntity.ok(response);
        } catch (WebClientResponseException e) {
            return ResponseEntity.status(e.getStatusCode()).body(null);
        }
    }
}
