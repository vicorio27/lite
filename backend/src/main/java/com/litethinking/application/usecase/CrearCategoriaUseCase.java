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
public class CrearCategoriaUseCase {

    private final CategoriaRepository categoriaRepository;

    public CategoriaResponseDto execute(CategoriaRequestDto dto) {
        Categoria categoria = CategoriaMapper.toDomain(dto);
        Categoria guardada = categoriaRepository.save(categoria);
        return CategoriaMapper.toResponseDto(guardada);
    }
}
