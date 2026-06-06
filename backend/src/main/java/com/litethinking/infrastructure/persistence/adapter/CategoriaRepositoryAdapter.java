package com.litethinking.infrastructure.persistence.adapter;

import com.litethinking.domain.model.Categoria;
import com.litethinking.domain.repository.CategoriaRepository;
import com.litethinking.infrastructure.persistence.entity.CategoriaEntity;
import com.litethinking.infrastructure.persistence.repository.CategoriaJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class CategoriaRepositoryAdapter implements CategoriaRepository {

    private final CategoriaJpaRepository categoriaJpaRepository;

    @Override
    public Optional<Categoria> findById(Long id) {
        return categoriaJpaRepository.findById(id)
                .map(e -> Categoria.builder().id(e.getId()).nombre(e.getNombre()).build());
    }

    @Override
    public List<Categoria> findAll() {
        return categoriaJpaRepository.findAll().stream()
                .map(e -> Categoria.builder().id(e.getId()).nombre(e.getNombre()).build())
                .toList();
    }

    @Override
    public Categoria save(Categoria categoria) {
        CategoriaEntity entity = CategoriaEntity.builder()
                .id(categoria.getId())
                .nombre(categoria.getNombre())
                .build();
        CategoriaEntity guardado = categoriaJpaRepository.save(entity);
        return Categoria.builder().id(guardado.getId()).nombre(guardado.getNombre()).build();
    }

    @Override
    public void deleteById(Long id) {
        categoriaJpaRepository.deleteById(id);
    }

    @Override
    public boolean existsById(Long id) {
        return categoriaJpaRepository.existsById(id);
    }
}
