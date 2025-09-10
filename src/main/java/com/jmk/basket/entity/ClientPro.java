package com.jmk.basket.entity;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.util.Set;

@Entity
@Getter @Setter @AllArgsConstructor @NoArgsConstructor
@SuperBuilder
public class ClientPro extends Client{
    private String socialReason;
    private String siren;
    @Positive
    private Integer tvaNumber ;
    @Positive
    private Long turnover;

    @OneToMany(mappedBy = "clientPro", cascade = CascadeType.ALL)
    @JsonManagedReference
    private Set<Basket> baskets;

}
