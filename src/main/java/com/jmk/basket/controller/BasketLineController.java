package com.jmk.basket.controller;

import com.jmk.basket.dto.BasketLineDTO;
import com.jmk.basket.entity.BasketLine;
import com.jmk.basket.service.BasketLineService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping(value = "api/v1/basket-line")
public class BasketLineController {
    private final BasketLineService basketLineService;

    public BasketLineController(BasketLineService basketLineService) {
        this.basketLineService = basketLineService;
    }

    @GetMapping
    ResponseEntity<List<BasketLine>> getAll(){
        return ResponseEntity.ok(this.basketLineService.getAll());
    }

    @GetMapping("{id}")
    ResponseEntity<Optional<BasketLine>> get(@PathVariable Long id){
        return ResponseEntity.ok(this.basketLineService.get(id));
    }

    @PostMapping
    ResponseEntity<BasketLine> create(@RequestBody BasketLineDTO basketLineDTO){
        return ResponseEntity.ok(this.basketLineService.create(basketLineDTO));
    }

    @DeleteMapping("/{id}")
    ResponseEntity<Void> delete(@PathVariable Long id){
        this.basketLineService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
