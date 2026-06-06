package com.litethinking.application.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OrdenRequestDto {
    @NotNull(message = "El cliente es obligatorio")
    private Long clienteId;
    @NotEmpty(message = "La orden debe tener al menos un producto")
    @Valid
    private List<OrdenDetalleRequestDto> detalles;
}
