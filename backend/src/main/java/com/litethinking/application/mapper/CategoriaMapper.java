package com.litethinking.application.mapper;

import com.litethinking.application.dto.CategoriaRequestDto;
import com.litethinking.application.dto.CategoriaResponseDto;
import com.litethinking.domain.model.Categoria;

public class CategoriaMapper {

    public static Categoria toDomain(CategoriaRequestDto dto) {
        return Categoria.builder()
                .nombre(dto.getNombre())
                .build();
    }

    public static CategoriaResponseDto toResponseDto(Categoria categoria) {
        return CategoriaResponseDto.builder()
                .id(categoria.getId())
                .nombre(categoria.getNombre())
                .build();
    }
}
