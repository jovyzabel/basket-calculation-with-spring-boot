package com.jmk.basket.service;

import com.jmk.basket.dto.BasketLineDTO;
import com.jmk.basket.entity.BasketLine;
import com.jmk.basket.entity.Client;
import com.jmk.basket.entity.Product;
import com.jmk.basket.mapper.BasketLineMapper;
import com.jmk.basket.repository.BasketLineRepository;
import com.jmk.basket.repository.BasketRepository;
import com.jmk.basket.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BasketLineServiceImpl implements BasketLineService{
    private final BasketLineRepository basketLineRepository;
    private final ProductRepository productRepository;
    private final BasketRepository basketRepository;
    private final BasketLineMapper basketLineMapper;

    public BasketLineServiceImpl(BasketLineRepository basketLineRepository, ProductRepository productRepository, BasketRepository basketRepository, BasketLineMapper basketLineMapper) {
        this.basketLineRepository = basketLineRepository;
        this.productRepository = productRepository;
        this.basketRepository = basketRepository;
        this.basketLineMapper = basketLineMapper;
    }


    @Override
    public BasketLine create(BasketLineDTO basketLineDTO) {
        return this.basketLineRepository
                .save(this.basketLineMapper.toEntity(basketLineDTO));
    }

    @Override
    public void delete(Long id) {
        this.basketLineRepository.deleteById(id);
    }

    @Override
    public Optional<BasketLine> get(Long id) {
        return this.basketLineRepository.findById(id);
    }

    @Override
    public List<BasketLine> getAll() {
        return this.basketLineRepository.findAll();
    }

}
