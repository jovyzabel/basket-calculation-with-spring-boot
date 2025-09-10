package com.jmk.basket.service;

import com.jmk.basket.dto.BasketLineDTO;
import com.jmk.basket.entity.BasketLine;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public interface BasketLineService {
    BasketLine create(BasketLineDTO basketLineDTO);
    void delete(Long id);
    Optional<BasketLine> get(Long id);
    List<BasketLine> getAll();
}
