package com.litethinking.infrastructure.persistence.adapter;

import com.litethinking.domain.enums.RolNombre;
import com.litethinking.domain.model.Rol;
import com.litethinking.domain.repository.RolRepository;
import com.litethinking.infrastructure.persistence.entity.RolEntity;
import com.litethinking.infrastructure.persistence.repository.RolJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@RequiredArgsConstructor
public class RolRepositoryAdapter implements RolRepository {

    private final RolJpaRepository rolJpaRepository;

    @Override
    public Optional<Rol> findByNombre(RolNombre nombre) {
        return rolJpaRepository.findByNombre(nombre)
                .map(e -> Rol.builder().id(e.getId()).nombre(e.getNombre()).build());
    }

    @Override
    public Optional<Rol> findById(Long id) {
        return rolJpaRepository.findById(id)
                .map(e -> Rol.builder().id(e.getId()).nombre(e.getNombre()).build());
    }
}
