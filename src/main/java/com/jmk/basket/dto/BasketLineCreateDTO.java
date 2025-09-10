package com.jmk.basket.dto;

public record BasketLineCreateDTO(
        Long productId,
        Integer quantity
) {
}
