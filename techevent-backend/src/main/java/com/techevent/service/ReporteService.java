package com.techevent.service;

import com.itextpdf.io.font.constants.StandardFonts;
import com.itextpdf.kernel.colors.ColorConstants;
import com.itextpdf.kernel.font.PdfFont;
import com.itextpdf.kernel.font.PdfFontFactory;
import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.element.Cell;
import com.itextpdf.layout.element.Paragraph;
import com.itextpdf.layout.element.Table;
import com.itextpdf.layout.properties.TextAlignment;
import com.itextpdf.layout.properties.UnitValue;
import com.techevent.model.Evento;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ReporteService {

    private final EventoService eventoService;

    public byte[] generarReporteEventosPDF() throws IOException {
        List<Evento> eventos = eventoService.findAllForReport();

        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        PdfWriter writer = new PdfWriter(baos);
        PdfDocument pdfDoc = new PdfDocument(writer);
        Document document = new Document(pdfDoc);

        // Fuentes
        PdfFont boldFont = PdfFontFactory.createFont(StandardFonts.HELVETICA_BOLD);
        PdfFont regularFont = PdfFontFactory.createFont(StandardFonts.HELVETICA);

        // Título
        Paragraph titulo = new Paragraph("TechEvent - Reporte de Eventos")
                .setFont(boldFont)
                .setFontSize(18)
                .setTextAlignment(TextAlignment.CENTER)
                .setMarginBottom(20);
        document.add(titulo);

        // Subtítulo
        Paragraph subtitulo = new Paragraph("Listado completo de eventos y ponentes asociados")
                .setFont(regularFont)
                .setFontSize(11)
                .setTextAlignment(TextAlignment.CENTER)
                .setMarginBottom(20)
                .setFontColor(ColorConstants.DARK_GRAY);
        document.add(subtitulo);

        // Tabla
        float[] columnWidths = {3, 2, 2, 3};
        Table table = new Table(UnitValue.createPercentArray(columnWidths))
                .useAllAvailableWidth();

        // Encabezados
        String[] headers = {"Nombre del Evento", "Tipo", "Fecha", "Nombre del Ponente"};
        for (String header : headers) {
            Cell headerCell = new Cell()
                    .add(new Paragraph(header).setFont(boldFont).setFontSize(10))
                    .setBackgroundColor(ColorConstants.LIGHT_GRAY)
                    .setTextAlignment(TextAlignment.CENTER)
                    .setPadding(8);
            table.addHeaderCell(headerCell);
        }

        // Filas de datos
        boolean alternate = false;
        for (Evento evento : eventos) {
            String ponenteNombre = evento.getPonente() != null ? evento.getPonente().getNombre() : "Sin asignar";

            String[] rowData = {
                    evento.getNombre(),
                    evento.getTipo(),
                    evento.getFecha(),
                    ponenteNombre
            };

            for (String data : rowData) {
                Cell cell = new Cell()
                        .add(new Paragraph(data != null ? data : "").setFont(regularFont).setFontSize(9))
                        .setPadding(6);
                if (alternate) {
                    cell.setBackgroundColor(new com.itextpdf.kernel.colors.DeviceRgb(240, 240, 240));
                }
                table.addCell(cell);
            }
            alternate = !alternate;
        }

        document.add(table);

        // Pie de página
        document.add(new Paragraph("\nTotal de eventos: " + eventos.size())
                .setFont(boldFont)
                .setFontSize(10)
                .setMarginTop(15));

        document.close();
        return baos.toByteArray();
    }
}
