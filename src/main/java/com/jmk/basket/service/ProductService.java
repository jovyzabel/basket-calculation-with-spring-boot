package com.jmk.basket.service;

import com.jmk.basket.entity.Product;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public interface ProductService {
    Product create(Product product);
    void delete(Long id);
    Optional<Product> getProduct(Long id);
    List<Product> getAll();
}
