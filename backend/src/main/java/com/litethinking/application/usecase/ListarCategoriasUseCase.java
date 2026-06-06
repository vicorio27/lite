package com.litethinking.application.usecase;

import com.litethinking.application.dto.CategoriaResponseDto;
import com.litethinking.application.mapper.CategoriaMapper;
import com.litethinking.domain.repository.CategoriaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ListarCategoriasUseCase {

    private final CategoriaRepository categoriaRepository;

    public List<CategoriaResponseDto> execute() {
        return categoriaRepository.findAll().stream()
                .map(CategoriaMapper::toResponseDto)
                .toList();
    }
}
