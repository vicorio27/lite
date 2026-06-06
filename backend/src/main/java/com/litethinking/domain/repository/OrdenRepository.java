package com.litethinking.domain.repository;

import com.litethinking.domain.model.Orden;

import java.util.List;
import java.util.Optional;

public interface OrdenRepository {
    Optional<Orden> findById(Long id);
    List<Orden> findAll();
    Orden save(Orden orden);
    void deleteById(Long id);
    boolean existsById(Long id);
}
