package com.jmk.basket.entity;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.util.Set;

@Entity
@Getter @Setter
@AllArgsConstructor @NoArgsConstructor
@SuperBuilder
public class ClientHuman extends Client {
    private String firstname;
    private String lastname;

    @OneToMany(mappedBy = "clientHuman", cascade = CascadeType.ALL)
    @JsonManagedReference
    private Set<Basket> baskets;
}
