package com.litethinking.application.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EmpresaResponseDto {
    private String nit;
    private String nombre;
    private String direccion;
    private String telefono;
}
