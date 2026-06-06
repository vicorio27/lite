package com.litethinking.entrypoint.rest.controller;

import com.litethinking.application.dto.UsuarioRequestDto;
import com.litethinking.application.dto.UsuarioResponseDto;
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
@RequestMapping("/api/v1/usuarios")
@RequiredArgsConstructor
@SecurityRequirement(name = "bearerAuth")
@Tag(name = "Usuarios", description = "Gestión de Usuarios")
public class UsuarioController {

    private final CrearUsuarioUseCase crearUsuarioUseCase;
    private final ListarUsuariosUseCase listarUsuariosUseCase;
    private final ObtenerUsuarioUseCase obtenerUsuarioUseCase;
    private final EliminarUsuarioUseCase eliminarUsuarioUseCase;

    @PostMapping
    @Operation(summary = "Crear usuario", description = "Requiere rol ADMIN")
    public ResponseEntity<UsuarioResponseDto> create(@Valid @RequestBody UsuarioRequestDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(crearUsuarioUseCase.execute(dto));
    }

    @GetMapping
    @Operation(summary = "Listar usuarios")
    public ResponseEntity<List<UsuarioResponseDto>> list() {
        return ResponseEntity.ok(listarUsuariosUseCase.execute());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener usuario por ID")
    public ResponseEntity<UsuarioResponseDto> get(@PathVariable Long id) {
        return ResponseEntity.ok(obtenerUsuarioUseCase.execute(id));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar usuario", description = "Requiere rol ADMIN")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        eliminarUsuarioUseCase.execute(id);
        return ResponseEntity.noContent().build();
    }
}
