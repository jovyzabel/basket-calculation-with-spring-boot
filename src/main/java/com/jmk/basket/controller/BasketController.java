package com.jmk.basket.controller;

import com.jmk.basket.dto.BasketDTO;
import com.jmk.basket.entity.Basket;
import com.jmk.basket.service.BasketService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping(value = "api/v1/baskets")
public class BasketController {
    private final BasketService basketService;

    public BasketController(BasketService basketService) {
        this.basketService = basketService;
    }

    @GetMapping
    ResponseEntity<List<Basket>> getAll(){
        return ResponseEntity.ok(this.basketService.getAll());
    }
    @GetMapping("{id}")
    ResponseEntity<Optional<Basket>> get(@PathVariable Long id){
        return ResponseEntity.ok(this.basketService.get(id));
    }
    @GetMapping("/{id}/total")
    public ResponseEntity<Double> getBasketTotal(@PathVariable Long id) {
        return ResponseEntity.ok(basketService.calculateTotal(id));
    }
    @PostMapping
    ResponseEntity<Optional<Basket>> create(@RequestBody BasketDTO basketDTO){
        return ResponseEntity.ok(Optional.ofNullable(this.basketService.create(basketDTO)));
    }
    @DeleteMapping("/{id}")
    ResponseEntity<Void> delete(@PathVariable Long id){
        this.basketService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
