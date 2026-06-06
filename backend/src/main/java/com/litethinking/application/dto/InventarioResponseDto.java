package com.litethinking.application.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class InventarioResponseDto {
    private Long id;
    private String nitEmpresa;
    private String nombreEmpresa;
    private String productoCodigo;
    private String nombreProducto;
    private Integer stock;
}
