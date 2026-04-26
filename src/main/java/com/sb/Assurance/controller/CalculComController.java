package com.sb.Assurance.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import com.sb.Assurance.service.CalculCommercialeServiceImpl;

@Tag(name = "Calcul Commerciale", description = "Calcul de prime pour voiture commerciale")
@CrossOrigin(origins = "*", allowedHeaders = "*")
@RestController
@RequestMapping("/calculcommerciale")
public class CalculComController {

    @Autowired
    private CalculCommercialeServiceImpl commercialeService;

    @Operation(summary = "Calculer la prime voiture commerciale [User]")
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
        return commercialeService.CalculApayer(cv, MF, vot, classe, nbplace, bgl, assis);
    }
}
