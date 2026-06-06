package com.litethinking.infrastructure.persistence.repository;

import com.litethinking.infrastructure.persistence.entity.InventarioEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface InventarioJpaRepository extends JpaRepository<InventarioEntity, Long> {
    List<InventarioEntity> findByEmpresaNit(String nit);
    Optional<InventarioEntity> findByEmpresaNitAndProductoCodigo(String nit, String codigo);
}
