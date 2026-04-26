package com.sb.Assurance.controller;

import java.util.List;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import com.sb.Assurance.entities.Voiture;
import com.sb.Assurance.reponses.MessageResponse;
import com.sb.Assurance.service.VoitureServiceImpl;

@Tag(name = "Voiture", description = "Gestion des véhicules assurés")
@CrossOrigin(origins = "*", allowedHeaders = "*")
@RestController
@RequestMapping("/voiture")
public class VoitureController {

    @Autowired
    private VoitureServiceImpl voitureService;

    @Operation(summary = "Lister toutes les voitures")
    @PreAuthorize("hasAuthority('User')")
    @GetMapping
    public List<Voiture> findAll() {
        return voitureService.findAll();
    }

    @Operation(summary = "Ajouter une voiture à un client (par CIN)")
    @PreAuthorize("hasAuthority('User')")
    @PostMapping("/{cinClient}")
    public MessageResponse save(
            @RequestBody Voiture voiture,
            @Parameter(description = "CIN du client") @PathVariable("cinClient") Long idClient) {
        return voitureService.save(voiture, idClient);
    }

    @Operation(summary = "Modifier une voiture")
    @PreAuthorize("hasAuthority('User')")
    @PutMapping("/{idVoiture}/{idClient}")
    public MessageResponse update(
            @RequestBody Voiture voiture,
            @PathVariable Long idVoiture,
            @PathVariable Long idClient) {
        return voitureService.update(voiture, idVoiture, idClient);
    }

    @Operation(summary = "Trouver une voiture par ID")
    @PreAuthorize("hasAuthority('User')")
    @GetMapping("/{id}")
    public Voiture findById(@PathVariable Long id) {
        return voitureService.findById(id);
    }

    @Operation(summary = "Supprimer une voiture")
    @PreAuthorize("hasAuthority('User')")
    @DeleteMapping("/{id}")
    public MessageResponse delete(@PathVariable Long id) {
        return voitureService.delete(id);
    }

    /**
     * CORRECTION BUG : Le paramètre était annoté @PathVariable String id
     * mais utilisé comme matricule (String). Renommé pour clarté.
     * Ajout d'un contrôle d'erreur si matricule introuvable.
     */
    @Operation(summary = "Calculer la prime d'assurance (par matricule)")
    @PreAuthorize("hasAuthority('User')")
    @GetMapping("/calcul/{matricule}")
    public ResponseEntity<?> calcul(
            @Parameter(description = "Matricule de la voiture") @PathVariable String matricule) {
        try {
            double montant = voitureService.calcul(matricule);
            return ResponseEntity.ok(montant);
        } catch (NullPointerException e) {
            return ResponseEntity.badRequest()
                    .body(new MessageResponse(false, "Echec", "Voiture avec matricule '" + matricule + "' introuvable."));
        }
    }
}
