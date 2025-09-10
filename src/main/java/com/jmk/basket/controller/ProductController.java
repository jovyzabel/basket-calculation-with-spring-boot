package com.jmk.basket.controller;

import com.jmk.basket.entity.Product;
import com.jmk.basket.service.ProductService;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping(value="api/v1/products")
public class ProductController {
    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping
    ResponseEntity<List<Product>> getAll(){
        return ResponseEntity.ok(this.productService.getAll());
    }

    @GetMapping("/{id}")
    ResponseEntity<Optional<Product>> get(@PathVariable Long id){
        return ResponseEntity.ok(this.productService.getProduct(id));
    }

    @PostMapping
    ResponseEntity<Product> create(@RequestBody Product product){
        return ResponseEntity.ok(this.productService.create(product));
    }
    @DeleteMapping("/{id}")
    ResponseEntity<Void>delete(@PathVariable Long id){
        this.productService.delete(id);
        return ResponseEntity.noContent().build();
    }

}
