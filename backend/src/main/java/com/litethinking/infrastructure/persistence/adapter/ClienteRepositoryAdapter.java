package com.litethinking.infrastructure.persistence.adapter;

import com.litethinking.domain.model.Cliente;
import com.litethinking.domain.repository.ClienteRepository;
import com.litethinking.infrastructure.persistence.entity.ClienteEntity;
import com.litethinking.infrastructure.persistence.repository.ClienteJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class ClienteRepositoryAdapter implements ClienteRepository {

    private final ClienteJpaRepository clienteJpaRepository;

    @Override
    public Optional<Cliente> findById(Long id) {
        return clienteJpaRepository.findById(id)
                .map(e -> Cliente.builder().id(e.getId()).nombre(e.getNombre()).email(e.getEmail()).build());
    }

    @Override
    public List<Cliente> findAll() {
        return clienteJpaRepository.findAll().stream()
                .map(e -> Cliente.builder().id(e.getId()).nombre(e.getNombre()).email(e.getEmail()).build())
                .toList();
    }

    @Override
    public Cliente save(Cliente cliente) {
        ClienteEntity entity = ClienteEntity.builder()
                .id(cliente.getId())
                .nombre(cliente.getNombre())
                .email(cliente.getEmail())
                .build();
        ClienteEntity guardado = clienteJpaRepository.save(entity);
        return Cliente.builder().id(guardado.getId()).nombre(guardado.getNombre()).email(guardado.getEmail()).build();
    }

    @Override
    public void deleteById(Long id) {
        clienteJpaRepository.deleteById(id);
    }

    @Override
    public boolean existsById(Long id) {
        return clienteJpaRepository.existsById(id);
    }
}
