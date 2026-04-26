package com.sb.Assurance.controller;

import java.util.List;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import com.sb.Assurance.entities.Agence;
import com.sb.Assurance.reponses.MessageResponse;
import com.sb.Assurance.service.AgenceServiceImpl;

@Tag(name = "Agence", description = "Gestion des agences d'assurance")
@CrossOrigin(origins = "*", allowedHeaders = "*")
@RestController
@RequestMapping("/agence")
public class AgenceController {

    @Autowired
    private AgenceServiceImpl agenceService;

    @Operation(summary = "Créer une agence [Admin]")
    @PreAuthorize("hasAuthority('Admin')")
    @PostMapping
    public MessageResponse save(@RequestBody Agence agence) {
        return agenceService.save(agence);
    }

    @Operation(summary = "Modifier une agence [Admin]")
    @PreAuthorize("hasAuthority('Admin')")
    @PutMapping("/{code}")
    public MessageResponse update(@PathVariable("code") Long id, @RequestBody Agence agence) {
        return agenceService.update(id, agence);
    }

    @Operation(summary = "Fermer une agence [Admin]")
    @PreAuthorize("hasAuthority('Admin')")
    @PutMapping("/fermer/{id}")
    public MessageResponse bloquer(@PathVariable Long id) {
        return agenceService.Bloquer(id);
    }

    @Operation(summary = "Ouvrir une agence [Admin]")
    @PreAuthorize("hasAuthority('Admin')")
    @PutMapping("/ouvrir/{id}")
    public MessageResponse debloquer(@PathVariable Long id) {
        return agenceService.Debloquer(id);
    }

    @Operation(summary = "Lister les agences fermées [Admin]")
    @PreAuthorize("hasAuthority('Admin')")
    @GetMapping("/bloquer")
    public List<Agence> findAllClosed() {
        return agenceService.findAllClosed();
    }

    @Operation(summary = "Lister les agences ouvertes")
    @GetMapping
    public List<Agence> findAllOpen() {
        return agenceService.findAllOpen();
    }

    @Operation(summary = "Trouver une agence par ID")
    @GetMapping("/{code}")
    public Agence findByID(@PathVariable("code") Long id) {
        return agenceService.findById(id);
    }
}
