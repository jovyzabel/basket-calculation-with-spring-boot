package com.jmk.basket.dto;

public record BasketLineDTO(
        Long productId,
        Long  basketId,
        Integer quantity
) {}
