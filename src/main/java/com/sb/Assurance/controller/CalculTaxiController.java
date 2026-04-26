package com.sb.Assurance.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import com.sb.Assurance.service.CalculTaxiServiceImpl;

@Tag(name = "Calcul Taxi", description = "Calcul de prime pour taxi")
@CrossOrigin(origins = "*", allowedHeaders = "*")
@RestController
@RequestMapping("/calculTaxi")
public class CalculTaxiController {

    @Autowired
    private CalculTaxiServiceImpl taxiService;

    @Operation(summary = "Calculer la prime taxi [User]")
    @PreAuthorize("hasAuthority('User')")
    @GetMapping("/calculPayer/{MF}/{voiture}/{classe}/{nbplace}/{BGL}/{Assis}")
    public double calculApayer(
            @PathVariable("MF") int MF,
            @PathVariable("voiture") int vot,
            @PathVariable("classe") int classe,
            @PathVariable("nbplace") int nbplace,
            @PathVariable("BGL") int bgl,
            @PathVariable("Assis") int assis) {
        return taxiService.CalculApayer(MF, vot, classe, nbplace, bgl, assis);
    }
}
