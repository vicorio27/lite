package com.litethinking.infrastructure.persistence.repository;

import com.litethinking.infrastructure.persistence.entity.ProductoEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProductoJpaRepository extends JpaRepository<ProductoEntity, String> {
    List<ProductoEntity> findByEmpresaNit(String nit);
}
