package com.litethinking.application.usecase;

import com.litethinking.application.dto.CategoriaResponseDto;
import com.litethinking.application.mapper.CategoriaMapper;
import com.litethinking.domain.repository.CategoriaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ObtenerCategoriaUseCase {

    private final CategoriaRepository categoriaRepository;

    public CategoriaResponseDto execute(Long id) {
        return categoriaRepository.findById(id)
                .map(CategoriaMapper::toResponseDto)
                .orElseThrow(() -> new RuntimeException("Categoría no encontrada"));
    }
}
