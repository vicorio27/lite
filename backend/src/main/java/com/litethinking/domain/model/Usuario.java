package com.litethinking.domain.model;

import com.litethinking.domain.valueobjects.Email;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Usuario {
    private Long id;
    private Email correo;
    private String password;
    private Rol rol;
}
