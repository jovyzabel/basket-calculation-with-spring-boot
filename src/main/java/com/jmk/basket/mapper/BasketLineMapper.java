package com.jmk.basket.mapper;

import com.jmk.basket.dto.BasketLineDTO;
import com.jmk.basket.entity.Basket;
import com.jmk.basket.entity.BasketLine;
import com.jmk.basket.entity.Product;
import com.jmk.basket.repository.BasketRepository;
import com.jmk.basket.repository.ProductRepository;
import jakarta.persistence.Column;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Component;

@Component
public class BasketLineMapper {
    private final ProductRepository productRepository;
    private final BasketRepository basketRepository;

    public BasketLineMapper(ProductRepository productRepository, BasketRepository basketRepository) {
        this.productRepository = productRepository;
        this.basketRepository = basketRepository;
    }

    public static BasketLineDTO toDto(BasketLine basketLine) {
        if (basketLine == null) return null;

        return new BasketLineDTO(
                basketLine.getProduct() != null ? basketLine.getProduct().getId() : null,
                basketLine.getBasket() != null ? basketLine.getBasket().getId() : null,
                basketLine.getQuantity()
        );
    }

    public BasketLine toEntity(BasketLineDTO basketLineDTO){
        Product product = productRepository.findById(basketLineDTO.productId())
                .orElseThrow(() -> new EntityNotFoundException("Product not found"));
        Basket basket = basketRepository.findById(basketLineDTO.basketId())
                .orElseThrow(() -> new EntityNotFoundException("Basket not found"));

        return BasketLine.builder()
                .quantity(basketLineDTO.quantity())
                .product(product)
                .basket(basket)
                .build();
    }
}
