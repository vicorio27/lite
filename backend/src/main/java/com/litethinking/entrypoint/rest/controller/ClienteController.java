package com.litethinking.entrypoint.rest.controller;

import com.litethinking.application.dto.ClienteRequestDto;
import com.litethinking.application.dto.ClienteResponseDto;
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
@RequestMapping("/api/v1/clientes")
@RequiredArgsConstructor
@SecurityRequirement(name = "bearerAuth")
@Tag(name = "Clientes", description = "CRUD de Clientes")
public class ClienteController {

    private final CrearClienteUseCase crearClienteUseCase;
    private final ListarClientesUseCase listarClientesUseCase;
    private final ObtenerClienteUseCase obtenerClienteUseCase;
    private final ActualizarClienteUseCase actualizarClienteUseCase;
    private final EliminarClienteUseCase eliminarClienteUseCase;

    @PostMapping
    @Operation(summary = "Crear cliente", description = "Requiere rol ADMIN")
    public ResponseEntity<ClienteResponseDto> create(@Valid @RequestBody ClienteRequestDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(crearClienteUseCase.execute(dto));
    }

    @GetMapping
    @Operation(summary = "Listar clientes")
    public ResponseEntity<List<ClienteResponseDto>> list() {
        return ResponseEntity.ok(listarClientesUseCase.execute());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener cliente por ID")
    public ResponseEntity<ClienteResponseDto> get(@PathVariable Long id) {
        return ResponseEntity.ok(obtenerClienteUseCase.execute(id));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar cliente", description = "Requiere rol ADMIN")
    public ResponseEntity<ClienteResponseDto> update(@PathVariable Long id, @Valid @RequestBody ClienteRequestDto dto) {
        return ResponseEntity.ok(actualizarClienteUseCase.execute(id, dto));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar cliente", description = "Requiere rol ADMIN")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        eliminarClienteUseCase.execute(id);
        return ResponseEntity.noContent().build();
    }
}
