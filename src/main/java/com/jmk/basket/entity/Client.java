package com.jmk.basket.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import lombok.*;
import lombok.experimental.SuperBuilder;

@Entity
@Inheritance(strategy = InheritanceType.TABLE_PER_CLASS)
@Setter @SuperBuilder
@NoArgsConstructor @AllArgsConstructor
public abstract class  Client {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "client_seq")
    @SequenceGenerator(name = "client_seq", sequenceName = "client_seq", allocationSize = 1)
    protected Long id;

    @Email
    @Column(nullable = false, unique = true)
    protected String email;

    public Long getId() {
        return id;
    }

    public String getEmail() {
        return email;
    }
}
