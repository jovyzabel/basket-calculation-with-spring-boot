package com.jmk.basket.controller;

import com.jmk.basket.entity.ClientPro;
import com.jmk.basket.service.ClientService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping(value = "api/v1/client-pro")
public class ClientProController {
    private final ClientService<ClientPro> clientService;

    public ClientProController(ClientService<ClientPro> clientService) {
        this.clientService = clientService;
    }

    @GetMapping
    ResponseEntity<List<ClientPro>> getAll(){
        return ResponseEntity.ok(this.clientService.getAllClient());
    }

    @GetMapping("/{id}")
    ResponseEntity<Optional<ClientPro>>get(@Valid @PathVariable Long id){
        return ResponseEntity.ok(this.clientService.get(id));
    }

    @PostMapping
    ResponseEntity<Optional<ClientPro>> create(@RequestBody ClientPro clientPro){
        return ResponseEntity.ok(this.clientService.create(clientPro));
    }

    @DeleteMapping("/{id}")
    ResponseEntity<Void>delete(@PathVariable Long id){
        this.clientService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
