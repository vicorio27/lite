package com.litethinking.application.usecase;

import com.litethinking.application.dto.CategoriaRequestDto;
import com.litethinking.application.dto.CategoriaResponseDto;
import com.litethinking.application.mapper.CategoriaMapper;
import com.litethinking.domain.model.Categoria;
import com.litethinking.domain.repository.CategoriaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ActualizarCategoriaUseCase {

    private final CategoriaRepository categoriaRepository;

    public CategoriaResponseDto execute(Long id, CategoriaRequestDto dto) {
        if (!categoriaRepository.existsById(id)) {
            throw new RuntimeException("Categoría no encontrada");
        }
        Categoria categoria = Categoria.builder()
                .id(id)
                .nombre(dto.getNombre())
                .build();
        Categoria guardada = categoriaRepository.save(categoria);
        return CategoriaMapper.toResponseDto(guardada);
    }
}
