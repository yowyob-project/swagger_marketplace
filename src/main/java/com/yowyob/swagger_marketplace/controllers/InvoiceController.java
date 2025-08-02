package com.yowyob.swagger_marketplace.controllers;

import com.yowyob.swagger_marketplace.models.Product;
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

import jakarta.servlet.http.HttpServletResponse;
import java.util.List;
import java.util.UUID;

@RestController
@CrossOrigin
@RequestMapping("/redirect-invoices")
//@Tag(name = "Invoice", description = "gestion des factures")
public class InvoiceController {

    @Autowired
    private WebClient backendWebClient; // WebClient pour rediriger la requête vers un autre service

    // Redirection pour générer une facture
    //@Operation(
    //        summary = "pour générer une facture PDF",
    //        description = "la génération de facture pour un client donné."
    //)
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Facture générée avec succès",
                    content = @Content(mediaType = "application/pdf", schema = @Schema(type = "string", format = "binary"))
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Requête invalide (ex. nom client manquant ou format des produits incorrect)",
                    content = @Content
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "Erreur du serveur distant",
                    content = @Content
            )
    })
    @PostMapping("/generate")
    public ResponseEntity<?> redirectGenerateInvoice(
            @RequestParam String customerName,
            @RequestBody List<Product> products,
            HttpServletResponse response) {

        try {
            // Redirection vers le service externe via WebClient
            byte[] invoicePdf = backendWebClient.post()
                    .uri("/api/invoices/generate")
                    .header("Content-Type", "application/json")
                    .bodyValue(products) // Transmettre la liste des produits
                    .retrieve()
                    .bodyToMono(byte[].class)
                    .block(); // Attendre la réponse

            // Écrire la réponse sous forme de fichier PDF
            response.setContentType("application/pdf");
            response.setHeader("Content-Disposition", "attachment; filename=invoice.pdf");
            response.getOutputStream().write(invoicePdf);
            response.getOutputStream().flush();

            return ResponseEntity.status(200).build(); // Requête traitée avec succès
        } catch (WebClientResponseException e) {
            return ResponseEntity.status(e.getStatusCode()).body("Erreur lors de la redirection : " + e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Erreur interne du serveur.");
        }
    }
}

