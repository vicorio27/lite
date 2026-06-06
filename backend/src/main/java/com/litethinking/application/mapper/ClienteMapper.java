package com.litethinking.application.mapper;

import com.litethinking.application.dto.ClienteRequestDto;
import com.litethinking.application.dto.ClienteResponseDto;
import com.litethinking.domain.model.Cliente;

public class ClienteMapper {

    public static Cliente toDomain(ClienteRequestDto dto) {
        return Cliente.builder()
                .nombre(dto.getNombre())
                .email(dto.getEmail())
                .build();
    }

    public static ClienteResponseDto toResponseDto(Cliente cliente) {
        return ClienteResponseDto.builder()
                .id(cliente.getId())
                .nombre(cliente.getNombre())
                .email(cliente.getEmail())
                .build();
    }
}
