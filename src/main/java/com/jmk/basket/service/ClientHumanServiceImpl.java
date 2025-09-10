package com.jmk.basket.service;

import com.jmk.basket.entity.ClientHuman;
import com.jmk.basket.repository.ClientHumanRepository;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ClientHumanServiceImpl implements ClientService<ClientHuman>{
    private final ClientHumanRepository clientHumanRepository;

    public ClientHumanServiceImpl(ClientHumanRepository clientHumanRepository) {
        this.clientHumanRepository = clientHumanRepository;
    }

    @Override
    public Optional<ClientHuman> create(ClientHuman clientHuman) {
        if(this.clientHumanRepository.findById(clientHuman.getId()).isPresent())
            throw new IllegalArgumentException("Client Already exist ");
        return Optional.of(this.clientHumanRepository.save(clientHuman));
    }

    @Override
    public void delete(Long id) {
        this.clientHumanRepository.deleteById(id);
    }

    @Override
    public Optional<ClientHuman> get(Long id) {
        return this.clientHumanRepository.findById(id);
    }

    @Override
    public List<ClientHuman> getAllClient() {
        return this.clientHumanRepository.findAll();
    }
}
