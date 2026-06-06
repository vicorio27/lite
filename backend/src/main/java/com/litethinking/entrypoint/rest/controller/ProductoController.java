package com.litethinking.entrypoint.rest.controller;

import com.litethinking.application.dto.ProductoRequestDto;
import com.litethinking.application.dto.ProductoResponseDto;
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
@RequestMapping("/api/v1/productos")
@RequiredArgsConstructor
@SecurityRequirement(name = "bearerAuth")
@Tag(name = "Productos", description = "CRUD de Productos")
public class ProductoController {

    private final CrearProductoUseCase crearProductoUseCase;
    private final ListarProductosUseCase listarProductosUseCase;
    private final ObtenerProductoUseCase obtenerProductoUseCase;
    private final ActualizarProductoUseCase actualizarProductoUseCase;
    private final EliminarProductoUseCase eliminarProductoUseCase;

    @PostMapping
    @Operation(summary = "Crear producto", description = "Requiere rol ADMIN")
    public ResponseEntity<ProductoResponseDto> create(@Valid @RequestBody ProductoRequestDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(crearProductoUseCase.execute(dto));
    }

    @GetMapping
    @Operation(summary = "Listar productos", description = "Disponible para ADMIN y EXTERNO")
    public ResponseEntity<List<ProductoResponseDto>> list() {
        return ResponseEntity.ok(listarProductosUseCase.execute());
    }

    @GetMapping("/{codigo}")
    @Operation(summary = "Obtener producto por código")
    public ResponseEntity<ProductoResponseDto> get(@PathVariable String codigo) {
        return ResponseEntity.ok(obtenerProductoUseCase.execute(codigo));
    }

    @PutMapping("/{codigo}")
    @Operation(summary = "Actualizar producto", description = "Requiere rol ADMIN")
    public ResponseEntity<ProductoResponseDto> update(@PathVariable String codigo, @Valid @RequestBody ProductoRequestDto dto) {
        return ResponseEntity.ok(actualizarProductoUseCase.execute(codigo, dto));
    }

    @DeleteMapping("/{codigo}")
    @Operation(summary = "Eliminar producto", description = "Requiere rol ADMIN")
    public ResponseEntity<Void> delete(@PathVariable String codigo) {
        eliminarProductoUseCase.execute(codigo);
        return ResponseEntity.noContent().build();
    }
}
