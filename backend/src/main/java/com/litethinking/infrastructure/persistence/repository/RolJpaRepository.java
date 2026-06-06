package com.litethinking.infrastructure.persistence.repository;

import com.litethinking.domain.enums.RolNombre;
import com.litethinking.infrastructure.persistence.entity.RolEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RolJpaRepository extends JpaRepository<RolEntity, Long> {
    Optional<RolEntity> findByNombre(RolNombre nombre);
}
