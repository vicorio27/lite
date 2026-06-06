package com.litethinking.application.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class InventarioEmailRequestDto {
    @NotBlank(message = "El destinatario es obligatorio")
    @Email(message = "El destinatario debe tener un formato válido")
    private String destinatario;
    private String asunto;
    private String mensaje;
}
