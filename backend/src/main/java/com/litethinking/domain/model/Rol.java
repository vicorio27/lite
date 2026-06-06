package com.litethinking.domain.model;

import com.litethinking.domain.enums.RolNombre;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Rol {
    private Long id;
    private RolNombre nombre;
}
