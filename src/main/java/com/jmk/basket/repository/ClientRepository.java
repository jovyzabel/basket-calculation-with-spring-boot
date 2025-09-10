package com.jmk.basket.repository;

import com.jmk.basket.entity.Client;
import org.springframework.context.annotation.Primary;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.NoRepositoryBean;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@NoRepositoryBean
public interface ClientRepository<T extends Client> extends JpaRepository<T, Long> {
    Optional<T> findByEmail(String email);
}
