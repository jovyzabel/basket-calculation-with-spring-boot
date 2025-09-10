package com.jmk.basket.repository;

import com.jmk.basket.entity.BasketLine;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BasketLineRepository extends JpaRepository<BasketLine, Long> {
}
