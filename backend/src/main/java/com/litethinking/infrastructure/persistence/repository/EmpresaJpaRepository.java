package com.litethinking.infrastructure.persistence.repository;

import com.litethinking.infrastructure.persistence.entity.EmpresaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmpresaJpaRepository extends JpaRepository<EmpresaEntity, String> {
}
