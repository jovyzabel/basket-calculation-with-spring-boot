package com.jmk.basket.service;

import com.jmk.basket.entity.Product;
import com.jmk.basket.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductServiceImpl implements ProductService{
    private final ProductRepository productRepository;

    public ProductServiceImpl(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Override
    public Product create(Product product) {
        if(product != null)
        return this.productRepository.save(product);
        else throw new IllegalArgumentException("Not found");
    }

    @Override
    public void delete(Long id) {
        this.productRepository.deleteById(id);
    }

    @Override
    public Optional<Product> getProduct(Long id) {
        return this.productRepository.findById(id);
    }

    @Override
    public List<Product> getAll() {
        return this.productRepository.findAll();
    }


}
