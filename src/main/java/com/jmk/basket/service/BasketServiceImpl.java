package com.jmk.basket.service;

import com.jmk.basket.dto.BasketDTO;
import com.jmk.basket.entity.Basket;
import com.jmk.basket.entity.Client;
import com.jmk.basket.mapper.BasketMapper;
import com.jmk.basket.repository.BasketRepository;
import com.jmk.basket.utility.PriceCalculator;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BasketServiceImpl implements BasketService {

    private final BasketRepository basketRepository;
    private final BasketMapper basketMapper;
    public BasketServiceImpl(BasketRepository basketRepository, BasketMapper basketMapper) {
        this.basketRepository = basketRepository;
        this.basketMapper = basketMapper;
    }

    @Override
    public Basket create(BasketDTO basketDTO) {
        return this.basketRepository.save(this.basketMapper.toEntity(basketDTO));
    }

    @Override
    public void delete(Long id) {
        this.basketRepository.deleteById(id);
    }

    @Override
    public Optional<Basket> get(Long id) {
        return this.basketRepository.findById(id);
    }

    @Override
    public List<Basket> getAll() {
        return this.basketRepository.findAll();
    }

    @Override
    public Double calculateTotal(Long basketId) {
        Basket basket = basketRepository.findById(basketId)
                .orElseThrow(() -> new EntityNotFoundException("Basket not found"));

        boolean isHuman = basket.getClientHuman() != null;

        Long turnover = (basket.getClientPro() != null) ? basket.getClientPro().getTurnover() : null;

        return basket.getLines().stream()
                .mapToDouble(line -> {
                    double unitPrice = PriceCalculator.getPrice(line.getProduct().getType(), isHuman, turnover);
                    return unitPrice * line.getQuantity();
                })
                .sum();
    }

}
