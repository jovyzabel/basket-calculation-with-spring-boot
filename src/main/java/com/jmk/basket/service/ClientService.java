package com.jmk.basket.service;

import com.jmk.basket.repository.ClientHumanRepository;
import com.jmk.basket.repository.ClientProRepository;
import com.jmk.basket.repository.ClientRepository;

import java.util.List;
import java.util.Optional;
import java.util.Set;

public interface ClientService<T> {
    Optional<T> create(T t);
    void delete(Long id);
    Optional<T> get(Long id);
    List<T> getAllClient();
}
