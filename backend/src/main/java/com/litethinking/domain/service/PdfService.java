package com.litethinking.domain.service;

import com.litethinking.application.dto.InventarioResponseDto;

import java.io.ByteArrayOutputStream;
import java.util.List;

public interface PdfService {
    ByteArrayOutputStream generarInventarioPdf(List<InventarioResponseDto> inventario);
}
