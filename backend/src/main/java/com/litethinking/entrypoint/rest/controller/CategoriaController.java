package com.litethinking.entrypoint.rest.controller;

import com.litethinking.application.dto.CategoriaRequestDto;
import com.litethinking.application.dto.CategoriaResponseDto;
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
@RequestMapping("/api/v1/categorias")
@RequiredArgsConstructor
@SecurityRequirement(name = "bearerAuth")
@Tag(name = "Categorías", description = "CRUD de Categorías")
public class CategoriaController {

    private final CrearCategoriaUseCase crearCategoriaUseCase;
    private final ListarCategoriasUseCase listarCategoriasUseCase;
    private final ObtenerCategoriaUseCase obtenerCategoriaUseCase;
    private final ActualizarCategoriaUseCase actualizarCategoriaUseCase;
    private final EliminarCategoriaUseCase eliminarCategoriaUseCase;

    @PostMapping
    @Operation(summary = "Crear categoría", description = "Requiere rol ADMIN")
    public ResponseEntity<CategoriaResponseDto> create(@Valid @RequestBody CategoriaRequestDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(crearCategoriaUseCase.execute(dto));
    }

    @GetMapping
    @Operation(summary = "Listar categorías")
    public ResponseEntity<List<CategoriaResponseDto>> list() {
        return ResponseEntity.ok(listarCategoriasUseCase.execute());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener categoría por ID")
    public ResponseEntity<CategoriaResponseDto> get(@PathVariable Long id) {
        return ResponseEntity.ok(obtenerCategoriaUseCase.execute(id));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar categoría", description = "Requiere rol ADMIN")
    public ResponseEntity<CategoriaResponseDto> update(@PathVariable Long id, @Valid @RequestBody CategoriaRequestDto dto) {
        return ResponseEntity.ok(actualizarCategoriaUseCase.execute(id, dto));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar categoría", description = "Requiere rol ADMIN")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        eliminarCategoriaUseCase.execute(id);
        return ResponseEntity.noContent().build();
    }
}
