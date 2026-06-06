package com.litethinking.application.mapper;

import com.litethinking.application.dto.EmpresaRequestDto;
import com.litethinking.application.dto.EmpresaResponseDto;
import com.litethinking.domain.model.Empresa;
import com.litethinking.domain.valueobjects.Nit;

public class EmpresaMapper {

    public static Empresa toDomain(EmpresaRequestDto dto) {
        return Empresa.builder()
                .nit(new Nit(dto.getNit()))
                .nombre(dto.getNombre())
                .direccion(dto.getDireccion())
                .telefono(dto.getTelefono())
                .build();
    }

    public static EmpresaResponseDto toResponseDto(Empresa empresa) {
        return EmpresaResponseDto.builder()
                .nit(empresa.getNit().toString())
                .nombre(empresa.getNombre())
                .direccion(empresa.getDireccion())
                .telefono(empresa.getTelefono())
                .build();
    }
}
