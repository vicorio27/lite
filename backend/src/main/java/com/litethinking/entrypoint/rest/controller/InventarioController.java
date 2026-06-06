package com.litethinking.entrypoint.rest.controller;

import com.litethinking.application.dto.InventarioEmailRequestDto;
import com.litethinking.application.dto.InventarioRequestDto;
import com.litethinking.application.dto.InventarioResponseDto;
import com.litethinking.application.usecase.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.ByteArrayOutputStream;
import java.util.List;

@RestController
@RequestMapping("/api/v1/inventario")
@RequiredArgsConstructor
@SecurityRequirement(name = "bearerAuth")
@Tag(name = "Inventario", description = "Gestión de Inventario, PDF y Email")
public class InventarioController {

    private final ListarInventarioUseCase listarInventarioUseCase;
    private final CrearInventarioUseCase crearInventarioUseCase;
    private final GenerarPdfInventarioUseCase generarPdfInventarioUseCase;
    private final EnviarPdfInventarioUseCase enviarPdfInventarioUseCase;

    @GetMapping
    @Operation(summary = "Listar inventario", description = "Disponible para ADMIN y EXTERNO")
    public ResponseEntity<List<InventarioResponseDto>> list() {
        return ResponseEntity.ok(listarInventarioUseCase.execute());
    }

    @PostMapping
    @Operation(summary = "Crear inventario", description = "Requiere rol ADMIN")
    public ResponseEntity<InventarioResponseDto> create(@Valid @RequestBody InventarioRequestDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(crearInventarioUseCase.execute(dto));
    }

    @GetMapping("/pdf")
    @Operation(summary = "Generar PDF de inventario", description = "Requiere rol ADMIN")
    public ResponseEntity<byte[]> generatePdf() {
        ByteArrayOutputStream pdf = generarPdfInventarioUseCase.execute();
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_PDF);
        headers.setContentDispositionFormData("attachment", "inventario.pdf");
        return new ResponseEntity<>(pdf.toByteArray(), headers, HttpStatus.OK);
    }

    @PostMapping("/enviar-email")
    @Operation(summary = "Enviar PDF por correo", description = "Requiere rol ADMIN")
    public ResponseEntity<Void> sendEmail(@Valid @RequestBody InventarioEmailRequestDto dto) {
        enviarPdfInventarioUseCase.execute(dto);
        return ResponseEntity.ok().build();
    }
}
