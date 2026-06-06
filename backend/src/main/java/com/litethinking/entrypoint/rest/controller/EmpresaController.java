package com.litethinking.entrypoint.rest.controller;

import com.litethinking.application.dto.EmpresaRequestDto;
import com.litethinking.application.dto.EmpresaResponseDto;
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
@RequestMapping("/api/v1/empresas")
@RequiredArgsConstructor
@SecurityRequirement(name = "bearerAuth")
@Tag(name = "Empresas", description = "CRUD de Empresas")
public class EmpresaController {

    private final CrearEmpresaUseCase crearEmpresaUseCase;
    private final ListarEmpresasUseCase listarEmpresasUseCase;
    private final ObtenerEmpresaUseCase obtenerEmpresaUseCase;
    private final ActualizarEmpresaUseCase actualizarEmpresaUseCase;
    private final EliminarEmpresaUseCase eliminarEmpresaUseCase;

    @PostMapping
    @Operation(summary = "Crear empresa", description = "Requiere rol ADMIN")
    public ResponseEntity<EmpresaResponseDto> create(@Valid @RequestBody EmpresaRequestDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(crearEmpresaUseCase.execute(dto));
    }

    @GetMapping
    @Operation(summary = "Listar empresas", description = "Disponible para ADMIN y EXTERNO")
    public ResponseEntity<List<EmpresaResponseDto>> list() {
        return ResponseEntity.ok(listarEmpresasUseCase.execute());
    }

    @GetMapping("/{nit}")
    @Operation(summary = "Obtener empresa por NIT")
    public ResponseEntity<EmpresaResponseDto> get(@PathVariable String nit) {
        return ResponseEntity.ok(obtenerEmpresaUseCase.execute(nit));
    }

    @PutMapping("/{nit}")
    @Operation(summary = "Actualizar empresa", description = "Requiere rol ADMIN")
    public ResponseEntity<EmpresaResponseDto> update(@PathVariable String nit, @Valid @RequestBody EmpresaRequestDto dto) {
        return ResponseEntity.ok(actualizarEmpresaUseCase.execute(nit, dto));
    }

    @DeleteMapping("/{nit}")
    @Operation(summary = "Eliminar empresa", description = "Requiere rol ADMIN")
    public ResponseEntity<Void> delete(@PathVariable String nit) {
        eliminarEmpresaUseCase.execute(nit);
        return ResponseEntity.noContent().build();
    }
}
