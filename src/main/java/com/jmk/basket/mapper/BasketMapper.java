package com.jmk.basket.mapper;

import com.jmk.basket.dto.BasketDTO;
import com.jmk.basket.dto.BasketLineCreateDTO;
import com.jmk.basket.dto.BasketLineDTO;
import com.jmk.basket.entity.Basket;
import com.jmk.basket.entity.BasketLine;
import com.jmk.basket.entity.ClientHuman;
import com.jmk.basket.entity.ClientPro;
import com.jmk.basket.entity.Product;
import com.jmk.basket.repository.ClientHumanRepository;
import com.jmk.basket.repository.ClientProRepository;
import com.jmk.basket.repository.ProductRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class BasketMapper {

    private final ClientHumanRepository clientHumanRepository;
    private final ClientProRepository clientProRepository;
    private final ProductRepository productRepository;

    public BasketMapper(ClientHumanRepository clientHumanRepository, ClientProRepository clientProRepository, ProductRepository productRepository) {
        this.clientHumanRepository = clientHumanRepository;
        this.clientProRepository = clientProRepository;
        this.productRepository = productRepository;
    }

    public BasketDTO toDto(Basket basket) {
        return new BasketDTO(
                basket.getClientHuman() != null ? basket.getClientHuman().getId() : null,
                basket.getClientPro() != null ? basket.getClientPro().getId() : null,
                basket.getLines().stream()
                        .map(line -> new BasketLineCreateDTO(
                                line.getProduct().getId(),
                                line.getQuantity()
                        ))
                        .collect(Collectors.toList())
        );
    }

    public Basket toEntity(BasketDTO dto) {
        Basket basket = new Basket();

        if (dto.clientHumanId() != null) {
            basket.setClientHuman(clientHumanRepository.findById(dto.clientHumanId())
                    .orElseThrow(() -> new EntityNotFoundException("ClientHuman not found")));
        }

        if (dto.clientProId() != null) {
            basket.setClientPro(clientProRepository.findById(dto.clientProId())
                    .orElseThrow(() -> new EntityNotFoundException("ClientPro not found")));
        }

        List<BasketLine> lines = dto.lines().stream().map(lineDTO -> {
            BasketLine line = new BasketLine();
            Product product = productRepository.findById(lineDTO.productId())
                    .orElseThrow(() -> new EntityNotFoundException("Product not found"));
            line.setProduct(product);
            line.setQuantity(lineDTO.quantity());
            line.setBasket(basket);
            return line;
        }).collect(Collectors.toList());

        basket.setLines(lines);
        return basket;
    }

}
