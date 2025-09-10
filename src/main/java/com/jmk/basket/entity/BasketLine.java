package com.jmk.basket.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import jakarta.validation.constraints.Positive;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Getter @Setter @Builder @NoArgsConstructor
@AllArgsConstructor
public class BasketLine {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Positive
    private Integer quantity;

    @ManyToOne(optional = false)
    private Product product;

    @ManyToOne(optional = false)
    @JsonBackReference
    private Basket basket;
}
