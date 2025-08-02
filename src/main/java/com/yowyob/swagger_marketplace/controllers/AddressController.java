package com.yowyob.swagger_marketplace.controllers;

import com.yowyob.swagger_marketplace.dtos.request.AddressCreateRequestDTO;
import com.yowyob.swagger_marketplace.dtos.response.AddressResponseDTO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.util.List;
import java.util.UUID;

//@RestController
//@CrossOrigin
//@RequestMapping("/addresses")
//@Tag(name = "Address ", description = "API Address service")
public class AddressController {

    @Autowired
    private WebClient backendWebClient;

    @PostMapping
    /*@Operation(
            summary = "Create a new address",
            description = "Creation of a new address to the backend service",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Address created successfully",
                            content = @Content(schema = @Schema(implementation = AddressResponseDTO.class))),
                    @ApiResponse(responseCode = "400", description = "Invalid input")
            }
    )*/
    public Mono<ResponseEntity<AddressResponseDTO>> createAddress(
            @Parameter(description = "User identifier", required = true)
            @RequestHeader("User-Id") UUID userId,

            @Parameter(description = "Address creation request payload", required = true)
            @Valid @RequestBody AddressCreateRequestDTO request) {

        return backendWebClient.post()
                .uri("/api/addresses")
                .header("User-Id", userId.toString())
                .bodyValue(request)
                .retrieve()
                .toEntity(AddressResponseDTO.class);
    }

    @GetMapping
    /*@Operation(
            summary = "Get user's addresses",
            description = "Retrieval of user addresses from the backend service",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Addresses retrieved successfully",
                            content = @Content(array = @ArraySchema(schema = @Schema(implementation = AddressResponseDTO.class)))
                    )
            }
    )*/
    public Mono<ResponseEntity<List<AddressResponseDTO>>> getUserAddresses(
            @Parameter(description = "User identifier", required = true)
            @RequestHeader("User-Id") UUID userId) {

        return backendWebClient.get()
                .uri("/api/addresses")
                .header("User-Id", userId.toString())
                .retrieve()
                .toEntityList(AddressResponseDTO.class);
    }

    @GetMapping("/{addressId}")
    /*@Operation(
            summary = "Get address by ID",
            description = "retrieval of a specific address by ID",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Address retrieved successfully",
                            content = @Content(schema = @Schema(implementation = AddressResponseDTO.class))),
                    @ApiResponse(responseCode = "404", description = "Address not found")
            }
    )*/
    public Mono<ResponseEntity<AddressResponseDTO>> getAddress(
            @Parameter(description = "ID of the address to retrieve", required = true)
            @PathVariable UUID addressId) {

        return backendWebClient.get()
                .uri("/api/addresses/{addressId}", addressId)
                .retrieve()
                .toEntity(AddressResponseDTO.class);
    }

    @PutMapping("/{addressId}")
    /*@Operation(
            summary = "Update address",
            description = "Update of an address",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Address updated successfully",
                            content = @Content(schema = @Schema(implementation = AddressResponseDTO.class))),
                    @ApiResponse(responseCode = "404", description = "Address not found"),
                    @ApiResponse(responseCode = "400", description = "Invalid input")
            }
    )*/
    public Mono<ResponseEntity<AddressResponseDTO>> updateAddress(
            @Parameter(description = "ID of the address to update", required = true)
            @PathVariable UUID addressId,

            @Parameter(description = "Address update request payload", required = true)
            @Valid @RequestBody AddressCreateRequestDTO request) {

        return backendWebClient.put()
                .uri("/api/addresses/{addressId}", addressId)
                .bodyValue(request)
                .retrieve()
                .toEntity(AddressResponseDTO.class);
    }

    @DeleteMapping("/{addressId}")
    /*@Operation(
            summary = "Delete address",
            description = "Deletion of an address",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Address deleted successfully"),
                    @ApiResponse(responseCode = "404", description = "Address not found")
            }
    )*/
    public Mono<ResponseEntity<Void>> deleteAddress(
            @Parameter(description = "ID of the address to delete", required = true)
            @PathVariable UUID addressId) {

        return backendWebClient.delete()
                .uri("/api/addresses/{addressId}", addressId)
                .retrieve()
                .toBodilessEntity();
    }

    @PutMapping("/{addressId}/set-default")
    /*@Operation(
            summary = "Set address as default",
            description = "Setting an address as default",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Address set as default successfully",
                            content = @Content(schema = @Schema(implementation = AddressResponseDTO.class))),
                    @ApiResponse(responseCode = "404", description = "Address not found")
            }
    )*/
    public Mono<ResponseEntity<AddressResponseDTO>> setDefaultAddress(
            @Parameter(description = "User identifier", required = true)
            @RequestHeader("User-Id") UUID userId,

            @Parameter(description = "ID of the address to set as default", required = true)
            @PathVariable UUID addressId) {

        return backendWebClient.put()
                .uri("/api/addresses/{addressId}/set-default", addressId)
                .header("User-Id", userId.toString())
                .retrieve()
                .toEntity(AddressResponseDTO.class);
    }
}

