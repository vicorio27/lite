package com.litethinking.application.usecase;

import com.litethinking.application.dto.InventarioEmailRequestDto;
import com.litethinking.application.dto.InventarioResponseDto;
import com.litethinking.domain.service.EmailService;
import com.litethinking.domain.service.PdfService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;
import java.util.List;

@Service
@RequiredArgsConstructor
public class EnviarPdfInventarioUseCase {

    private final ListarInventarioUseCase listarInventarioUseCase;
    private final PdfService pdfService;
    private final EmailService emailService;

    public void execute(InventarioEmailRequestDto request) {
        List<InventarioResponseDto> inventario = listarInventarioUseCase.execute();
        ByteArrayOutputStream pdf = pdfService.generarInventarioPdf(inventario);
        String asunto = request.getAsunto() != null ? request.getAsunto() : "Reporte de Inventario";
        String mensaje = request.getMensaje() != null ? request.getMensaje() : "Adjunto encontrará el reporte de inventario.";
        emailService.sendEmailWithAttachment(
                request.getDestinatario(),
                asunto,
                mensaje,
                pdf.toByteArray(),
                "inventario.pdf"
        );
    }
}
