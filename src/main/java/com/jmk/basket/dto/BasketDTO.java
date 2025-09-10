package com.jmk.basket.dto;

import java.util.List;

public record BasketDTO(
        Long clientHumanId,   // soit un id de client humain
        Long clientProId,     // soit un id de client pro
        List<BasketLineCreateDTO> lines
        ) {}
