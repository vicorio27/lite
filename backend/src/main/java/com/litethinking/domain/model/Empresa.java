package com.litethinking.domain.model;

import com.litethinking.domain.valueobjects.Nit;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Empresa {
    private Nit nit;
    private String nombre;
    private String direccion;
    private String telefono;
}
