package com.jmk.basket.controller;

import com.jmk.basket.entity.ClientHuman;
import com.jmk.basket.entity.ClientPro;
import com.jmk.basket.service.ClientService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping(value ="api/v1/client-human")
public class ClientHumanController {
    private final ClientService<ClientHuman> clientService;

    public ClientHumanController(ClientService<ClientHuman> clientService) {
        this.clientService = clientService;
    }

    @GetMapping
    ResponseEntity<List<ClientHuman>> getAll(){
        return ResponseEntity.ok(this.clientService.getAllClient());
    }

    @GetMapping("/{id}")
    ResponseEntity<Optional<ClientHuman>>get(@Valid @PathVariable Long id){
        return ResponseEntity.ok(this.clientService.get(id));
    }

    @PostMapping
    ResponseEntity<Optional<ClientHuman>> create(@RequestBody ClientHuman clientHuman){
        return ResponseEntity.ok(this.clientService.create(clientHuman));
    }

    @DeleteMapping("/{id}")
    ResponseEntity<Void>delete(@PathVariable Long id){
        this.clientService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
