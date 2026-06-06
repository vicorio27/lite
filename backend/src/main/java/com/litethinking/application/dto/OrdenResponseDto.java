package com.litethinking.application.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OrdenResponseDto {
    private Long id;
    private Long clienteId;
    private String nombreCliente;
    private LocalDateTime fecha;
    private BigDecimal total;
    private List<OrdenDetalleResponseDto> detalles;
}
