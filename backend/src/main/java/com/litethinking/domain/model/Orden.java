package com.litethinking.domain.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Orden {
    private Long id;
    private Cliente cliente;
    private LocalDateTime fecha;
    private BigDecimal total;
    private List<OrdenDetalle> detalles;
}
