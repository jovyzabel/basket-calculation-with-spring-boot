package com.jmk.basket.service;

import com.jmk.basket.dto.BasketDTO;
import com.jmk.basket.entity.Basket;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public interface BasketService {
    Basket create(BasketDTO basketDTO);
    void delete(Long id);
    Optional<Basket> get(Long id);
    List<Basket> getAll();
    Double calculateTotal(Long id);
}
