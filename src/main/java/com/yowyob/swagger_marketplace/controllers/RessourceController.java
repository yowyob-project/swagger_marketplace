package com.yowyob.swagger_marketplace.controllers;

import com.yowyob.swagger_marketplace.models.RessourceRequest;
import com.yowyob.swagger_marketplace.models.RessourceResponse;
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
@RequestMapping("/ressource-client")
@Tag(name = "Ressource", description = "Ressource management APIs")
public class RessourceController {
    @Autowired
    private WebClient backendWebClient;

    /**
     * Créer une ressource
     */
    @PostMapping("/create")
    @Operation(summary = "Créer une ressource",
            description = "Crée une nouvelle ressource")
    @ApiResponse(responseCode = "200", description = "Ressource créée avec succès",
            content = @Content(mediaType = "application/json", schema = @Schema(implementation = RessourceResponse.class)))
    @ApiResponse(responseCode = "400", description = "Requête invalide",
            content = @Content)
    public ResponseEntity<RessourceResponse> createRessource(
            @RequestBody RessourceRequest request,
            @RequestParam UUID ownerId,
            @RequestParam UUID categorieId
    ) {
        try {
            RessourceResponse response = backendWebClient.post()
                    .uri(uriBuilder -> uriBuilder.path("/api/v1/ressource/create")
                            .queryParamIfPresent("ownerId", Optional.ofNullable(ownerId))
                            .queryParamIfPresent("categorieId", Optional.ofNullable(categorieId))
                            .build())
                    .bodyValue(request)
                    .retrieve()
                    .bodyToMono(RessourceResponse.class)
                    .block(); // BLOQUANT

            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        } catch (WebClientResponseException e) {
            return ResponseEntity.status(e.getStatusCode()).body(null);
        }
    }

    /**
     * Récupérer une ressource par ID
     */
    @GetMapping("/{id}")
    @Operation(summary = "Obtenir une ressource",
            description = "Récupère une ressource par son ID")
    @ApiResponse(responseCode = "200", description = "Ressource récupérée avec succès",
            content = @Content(mediaType = "application/json", schema = @Schema(implementation = RessourceResponse.class)))
    @ApiResponse(responseCode = "404", description = "Ressource non trouvée",
            content = @Content)
    public ResponseEntity<RessourceResponse> getRessourceById(@PathVariable UUID id) {
        try {
            RessourceResponse response = backendWebClient.get()
                    .uri("/api/v1/ressource/{id}", id)
                    .retrieve()
                    .bodyToMono(RessourceResponse.class)
                    .block(); // BLOQUANT

            return ResponseEntity.ok(response);
        } catch (WebClientResponseException e) {
            return ResponseEntity.status(e.getStatusCode()).body(null);
        }
    }

    /**
     * Récupérer toutes les ressources
     */
    @GetMapping
    @Operation(summary = "Obtenir toutes les ressources",
            description = "Récupère toutes les ressources")
    @ApiResponse(responseCode = "200", description = "Ressources récupérées avec succès",
            content = @Content(mediaType = "application/json", schema = @Schema(implementation = RessourceResponse.class)))
    @ApiResponse(responseCode = "400", description = "Requête invalide",
            content = @Content)
    public ResponseEntity<List<RessourceResponse>> getAllRessources(
            @RequestParam(required = false) UUID ownerId,
            @RequestParam(required = false) UUID categorieId
    ) {
        try {
            List<RessourceResponse> responses = backendWebClient.get()
                    .uri(uriBuilder -> uriBuilder.path("/api/v1/ressource")
                            .queryParamIfPresent("ownerId", Optional.ofNullable(ownerId))
                            .queryParamIfPresent("categorieId", Optional.ofNullable(categorieId))
                            .build())
                    .retrieve()
                    .bodyToFlux(RessourceResponse.class)
                    .collectList()
                    .block(); // BLOQUANT

            return ResponseEntity.ok(responses);
        } catch (WebClientResponseException e) {
            return ResponseEntity.status(e.getStatusCode()).body(null);
        }
    }

    /**
     * Mettre à jour une ressource
     */
    @PutMapping("/update/{id}")
    @Operation(summary = "Mettre à jour une ressource",
            description = "Met à jour une ressource existante")
    @ApiResponse(responseCode = "200", description = "Ressource mise à jour avec succès",
            content = @Content(mediaType = "application/json", schema = @Schema(implementation = RessourceResponse.class)))
    @ApiResponse(responseCode = "400", description = "Requête invalide",
            content = @Content)
    public ResponseEntity<RessourceResponse> updateRessource(
            @PathVariable UUID id,
            @RequestBody RessourceRequest request,
            @RequestParam(required = false) UUID ownerId,
            @RequestParam(required = false) UUID catalogueId
    ) {
        try {
            RessourceResponse response = backendWebClient.put()
                    .uri(uriBuilder -> uriBuilder.path("/api/v1/ressource/update/{id}")
                            .queryParamIfPresent("ownerId", Optional.ofNullable(ownerId))
                            .queryParamIfPresent("catalogueId", Optional.ofNullable(catalogueId))
                            .build(id))
                    .bodyValue(request)
                    .retrieve()
                    .bodyToMono(RessourceResponse.class)
                    .block(); // BLOQUANT

            return ResponseEntity.ok(response);
        } catch (WebClientResponseException e) {
            return ResponseEntity.status(e.getStatusCode()).body(null);
        }
    }

    /**
     * Supprimer une ressource
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "Supprimer une ressource",
            description = "Supprime une ressource existante")
    @ApiResponse(responseCode = "200", description = "Ressource supprimée avec succès",
            content = @Content)
    @ApiResponse(responseCode = "404", description = "Ressource non trouvée",
            content = @Content)
    public ResponseEntity<String> deleteRessource(@PathVariable UUID id) {
        try {
            String response = backendWebClient.delete()
                    .uri("/api/v1/ressource/delete/{id}", id)
                    .retrieve()
                    .bodyToMono(String.class)
                    .block(); // BLOQUANT

            return ResponseEntity.ok(response);
        } catch (WebClientResponseException e) {
            return ResponseEntity.status(e.getStatusCode()).body(null);
        }
    }
}
