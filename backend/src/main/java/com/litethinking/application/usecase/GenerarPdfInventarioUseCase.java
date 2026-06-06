package com.litethinking.application.usecase;

import com.litethinking.application.dto.InventarioResponseDto;
import com.litethinking.domain.service.PdfService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;
import java.util.List;

@Service
@RequiredArgsConstructor
public class GenerarPdfInventarioUseCase {

    private final ListarInventarioUseCase listarInventarioUseCase;
    private final PdfService pdfService;

    public ByteArrayOutputStream execute() {
        List<InventarioResponseDto> inventario = listarInventarioUseCase.execute();
        return pdfService.generarInventarioPdf(inventario);
    }
}
