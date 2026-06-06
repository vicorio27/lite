package com.litethinking.domain.repository;

import com.litethinking.domain.model.Categoria;

import java.util.List;
import java.util.Optional;

public interface CategoriaRepository {
    Optional<Categoria> findById(Long id);
    List<Categoria> findAll();
    Categoria save(Categoria categoria);
    void deleteById(Long id);
    boolean existsById(Long id);
}
