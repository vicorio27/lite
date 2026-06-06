package com.litethinking.infrastructure.persistence.repository;

import com.litethinking.infrastructure.persistence.entity.OrdenEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrdenJpaRepository extends JpaRepository<OrdenEntity, Long> {
}
