package com.jmk.basket.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.*;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name="basket")
@Builder
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
@EntityListeners(AuditingEntityListener.class)
public class Basket {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDateTime createdAt;

    @ManyToOne
    @JoinColumn(name = "client_human_id")
    @JsonBackReference
    private ClientHuman clientHuman;

    @ManyToOne
    @JoinColumn(name = "client_pro_id")
    @JsonBackReference
    private ClientPro clientPro;

    @OneToMany(mappedBy = "basket", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference
    private List<BasketLine> lines = new ArrayList<>();

    @PrePersist
    void OnCreate(){
        this.createdAt = LocalDateTime.now();
    }
}
