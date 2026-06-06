package com.litethinking.entrypoint.rest.controller;

import com.litethinking.application.dto.OrdenRequestDto;
import com.litethinking.application.dto.OrdenResponseDto;
import com.litethinking.application.usecase.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/ordenes")
@RequiredArgsConstructor
@SecurityRequirement(name = "bearerAuth")
@Tag(name = "Órdenes", description = "CRUD de Órdenes")
public class OrdenController {

    private final CrearOrdenUseCase crearOrdenUseCase;
    private final ListarOrdenesUseCase listarOrdenesUseCase;
    private final ObtenerOrdenUseCase obtenerOrdenUseCase;

    @PostMapping
    @Operation(summary = "Crear orden", description = "Requiere rol ADMIN")
    public ResponseEntity<OrdenResponseDto> create(@Valid @RequestBody OrdenRequestDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(crearOrdenUseCase.execute(dto));
    }

    @GetMapping
    @Operation(summary = "Listar órdenes")
    public ResponseEntity<List<OrdenResponseDto>> list() {
        return ResponseEntity.ok(listarOrdenesUseCase.execute());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener orden por ID")
    public ResponseEntity<OrdenResponseDto> get(@PathVariable Long id) {
        return ResponseEntity.ok(obtenerOrdenUseCase.execute(id));
    }
}
