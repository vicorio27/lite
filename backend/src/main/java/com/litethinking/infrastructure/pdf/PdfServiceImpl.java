package com.litethinking.infrastructure.pdf;

import com.litethinking.application.dto.InventarioResponseDto;
import com.litethinking.domain.service.PdfService;
import com.lowagie.text.*;
import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;
import org.springframework.stereotype.Service;

import java.awt.Color;
import java.io.ByteArrayOutputStream;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Service
public class PdfServiceImpl implements PdfService {

    @Override
    public ByteArrayOutputStream generarInventarioPdf(List<InventarioResponseDto> inventario) {
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        Document document = new Document(PageSize.A4.rotate());
        try {
            PdfWriter.getInstance(document, out);
            document.open();

            Font titleFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 18, Color.DARK_GRAY);
            Paragraph title = new Paragraph("Reporte de Inventario", titleFont);
            title.setAlignment(Element.ALIGN_CENTER);
            document.add(title);

            Font dateFont = FontFactory.getFont(FontFactory.HELVETICA, 10, Color.GRAY);
            Paragraph date = new Paragraph("Generado: " + LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")), dateFont);
            date.setAlignment(Element.ALIGN_CENTER);
            document.add(date);
            document.add(Chunk.NEWLINE);

            PdfPTable table = new PdfPTable(5);
            table.setWidthPercentage(100);
            table.setWidths(new float[]{1.5f, 2f, 2f, 2.5f, 1f});

            Font headerFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 11, Color.WHITE);
            Color headerColor = new Color(44, 62, 80);
            String[] headers = {"ID", "Empresa", "Producto", "Código", "Stock"};
            for (String h : headers) {
                PdfPCell cell = new PdfPCell(new Phrase(h, headerFont));
                cell.setBackgroundColor(headerColor);
                cell.setHorizontalAlignment(Element.ALIGN_CENTER);
                cell.setPadding(6);
                table.addCell(cell);
            }

            Font rowFont = FontFactory.getFont(FontFactory.HELVETICA, 10, Color.BLACK);
            Color evenColor = new Color(236, 240, 241);
            boolean even = false;
            for (InventarioResponseDto i : inventario) {
                Color bg = even ? evenColor : Color.WHITE;
                addCell(table, String.valueOf(i.getId()), rowFont, bg);
                addCell(table, i.getNombreEmpresa(), rowFont, bg);
                addCell(table, i.getNombreProducto(), rowFont, bg);
                addCell(table, i.getProductoCodigo(), rowFont, bg);
                addCell(table, String.valueOf(i.getStock()), rowFont, bg);
                even = !even;
            }
            document.add(table);
            document.close();
        } catch (Exception e) {
            throw new RuntimeException("Error generando PDF: " + e.getMessage(), e);
        }
        return out;
    }

    private void addCell(PdfPTable table, String text, Font font, Color bg) {
        PdfPCell cell = new PdfPCell(new Phrase(text, font));
        cell.setBackgroundColor(bg);
        cell.setPadding(5);
        table.addCell(cell);
    }
}
