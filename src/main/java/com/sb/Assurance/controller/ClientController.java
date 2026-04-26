package com.sb.Assurance.controller;

import java.util.List;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import com.sb.Assurance.entities.Client;
import com.sb.Assurance.reponses.MessageResponse;
import com.sb.Assurance.service.ClientServiceImpl;

@Tag(name = "Client", description = "Gestion des clients")
@CrossOrigin(origins = "*", allowedHeaders = "*")
@RestController
@RequestMapping("/client")
public class ClientController {

    @Autowired
    private ClientServiceImpl clientService;

    @Operation(summary = "Lister les clients bloqués [User]")
    @PreAuthorize("hasAuthority('User')")
    @GetMapping("/bloquer")
    public List<Client> findAllBloquer() {
        return clientService.findAllBloquer();
    }

    @Operation(summary = "Lister les clients actifs")
    @GetMapping
    public List<Client> findAllDebloquer() {
        return clientService.findAllDebloquer();
    }

    @Operation(summary = "Créer un client (par ID agent) [User]")
    @PreAuthorize("hasAuthority('User')")
    @PostMapping("/{code}")
    public MessageResponse save(@PathVariable("code") Long id, @RequestBody Client client) {
        return clientService.save(client, id);
    }

    @Operation(summary = "Modifier un client [User]")
    @PreAuthorize("hasAuthority('User')")
    @PutMapping("/{code}/{idagent}")
    public MessageResponse update(@PathVariable("code") Long id, @PathVariable("idagent") Long idagent,
            @RequestBody Client client) {
        return clientService.update(id, idagent, client);
    }

    @Operation(summary = "Trouver un client par ID [User]")
    @PreAuthorize("hasAuthority('User')")
    @GetMapping("/{code}")
    public Client findById(@PathVariable("code") Long id) {
        return clientService.findById(id);
    }

    @Operation(summary = "Trouver un client par CIN [User]")
    @PreAuthorize("hasAuthority('User')")
    @GetMapping("/cin/{code}")
    public Client findByCin(@PathVariable("code") Long id) {
        return clientService.findByCin(id);
    }

    @Operation(summary = "Bloquer un client [User]")
    @PreAuthorize("hasAuthority('User')")
    @PutMapping("/bloquer/{id}")
    public MessageResponse bloquer(@PathVariable Long id) {
        return clientService.Bloquer(id);
    }

    @Operation(summary = "Débloquer un client [User]")
    @PreAuthorize("hasAuthority('User')")
    @PutMapping("/debloquer/{id}")
    public MessageResponse debloquer(@PathVariable Long id) {
        return clientService.Debloquer(id);
    }
}
