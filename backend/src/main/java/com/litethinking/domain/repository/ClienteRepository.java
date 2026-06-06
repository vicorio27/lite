package com.litethinking.domain.repository;

import com.litethinking.domain.model.Cliente;

import java.util.List;
import java.util.Optional;

public interface ClienteRepository {
    Optional<Cliente> findById(Long id);
    List<Cliente> findAll();
    Cliente save(Cliente cliente);
    void deleteById(Long id);
    boolean existsById(Long id);
}
