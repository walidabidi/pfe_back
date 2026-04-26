package com.sb.Assurance.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import com.sb.Assurance.service.CalculServiceImpl;

@Tag(name = "Calcul Privée", description = "Calcul de prime pour voiture privée")
@CrossOrigin(origins = "*", allowedHeaders = "*")
@RestController
@RequestMapping("/calcul")
public class CalculController {

    @Autowired
    private CalculServiceImpl assuranceService;

    @Operation(summary = "Calculer la prime voiture privée [User]")
    @PreAuthorize("hasAuthority('User')")
    @GetMapping("/calculPayer/{cv}/{MF}/{voiture}/{classe}/{nbplace}/{BGL}/{Assis}")
    public double calculApayer(
            @PathVariable("cv") int cv,
            @PathVariable("MF") int MF,
            @PathVariable("voiture") int vot,
            @PathVariable("classe") int classe,
            @PathVariable("nbplace") int nbplace,
            @PathVariable("BGL") int bgl,
            @PathVariable("Assis") int assis) {
        return assuranceService.CalculApayer(cv, MF, vot, classe, nbplace, bgl, assis);
    }
}
