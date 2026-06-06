package com.litethinking.application.mapper;

import com.litethinking.application.dto.UsuarioRequestDto;
import com.litethinking.application.dto.UsuarioResponseDto;
import com.litethinking.domain.model.Usuario;
import com.litethinking.domain.valueobjects.Email;

public class UsuarioMapper {

    public static Usuario toDomain(UsuarioRequestDto dto) {
        return Usuario.builder()
                .correo(new Email(dto.getCorreo()))
                .password(dto.getPassword())
                .build();
    }

    public static UsuarioResponseDto toResponseDto(Usuario usuario) {
        return UsuarioResponseDto.builder()
                .id(usuario.getId())
                .correo(usuario.getCorreo().toString())
                .rol(usuario.getRol().getNombre().name())
                .build();
    }
}
