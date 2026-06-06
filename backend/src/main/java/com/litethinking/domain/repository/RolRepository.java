package com.litethinking.domain.repository;

import com.litethinking.domain.model.Rol;
import com.litethinking.domain.enums.RolNombre;

import java.util.Optional;

public interface RolRepository {
    Optional<Rol> findByNombre(RolNombre nombre);
    Optional<Rol> findById(Long id);
}
