package com.jmk.basket.service;

import com.jmk.basket.entity.Client;
import com.jmk.basket.entity.ClientPro;
import com.jmk.basket.repository.ClientProRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class ClientProServiceImpl implements ClientService<ClientPro> {

    private final ClientProRepository clientProRepository;

    @Override
    public Optional<ClientPro> create(ClientPro clientPro) {
        if(this.clientProRepository.findById(clientPro.getId()).isPresent())
            throw new IllegalArgumentException("Client Already exist ");

        return Optional.of(this.clientProRepository.save(clientPro));
    }

    @Override
    public void delete(Long id) {
        this.clientProRepository.deleteById(id);
    }

    @Override
    public Optional<ClientPro> get(Long id) {
        return this.clientProRepository.findById(id);
    }

    @Override
    public List<ClientPro> getAllClient() {
        return this.clientProRepository.findAll();
    }
}
