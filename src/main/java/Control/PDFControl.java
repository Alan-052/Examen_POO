package Control;

import com.itextpdf.text.*;
import com.itextpdf.text.pdf.PdfWriter;

import java.io.FileOutputStream;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class PDFControl {

    public void generarPDF(List<String> productos, double total, String carpetaDestino, LocalDateTime fechaCompra) {
        // tamaño de página personalizado para que se parezca un ticket o nota de venta
        Rectangle pageSize = new Rectangle(216f, 842f); // Ancho: 216 puntos, Alto: 842 puntos
        Document document = new Document(pageSize, 36, 36, 36, 36); //márgenes

        try {
            //fecha y hora actual
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss");
            String timestamp = fechaCompra.format(formatter);
            // nombre del archivo PDF con la fecha y hora
            String rutaArchivo = carpetaDestino + "/Venta_" + timestamp + ".pdf";
            PdfWriter.getInstance(document, new FileOutputStream(rutaArchivo));
            document.open();

            //nombre de la empresa con letra TIMES ROMAN en negritas
            Font fontEncabezado = new Font(Font.FontFamily.TIMES_ROMAN, 18, Font.BOLD);
            Paragraph encabezado = new Paragraph("El restaurante Pancho", fontEncabezado);
            encabezado.setAlignment(Element.ALIGN_CENTER);
            document.add(encabezado);

            // Subititulo con TIMES ROMAN con italicas
            Font fontSubtitulo = new Font(Font.FontFamily.TIMES_ROMAN, 14, Font.ITALIC);
            Paragraph subtitulo = new Paragraph("La mejor comida de México", fontSubtitulo);
            subtitulo.setAlignment(Element.ALIGN_CENTER);
            document.add(subtitulo);
            document.add(Chunk.NEWLINE);

            // Agrega la fecha de la compra
            DateTimeFormatter displayFormatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
            Paragraph fecha = new Paragraph("Fecha de la compra: " + fechaCompra.format(displayFormatter));
            fecha.setAlignment(Element.ALIGN_RIGHT);
            document.add(fecha);
            document.add(Chunk.NEWLINE); // Línea en blanco

            // Agrega los detalles de la compra
            Paragraph detallesCompra = new Paragraph("Detalles de la Compra:");
            detallesCompra.setAlignment(Element.ALIGN_LEFT);
            document.add(detallesCompra);

            for (String producto : productos) {
                Paragraph detalleProducto = new Paragraph(producto);
                detalleProducto.setAlignment(Element.ALIGN_LEFT);
                document.add(detalleProducto);
            }

            Paragraph totalParrafo = new Paragraph("Total: $" + total);
            totalParrafo.setAlignment(Element.ALIGN_LEFT);
            document.add(totalParrafo);
            document.add(Chunk.NEWLINE); // Línea en blanco

            // Agrega el pie de página
            Paragraph piePagina = new Paragraph("Agradecemos su preferencia");
            piePagina.setAlignment(Element.ALIGN_CENTER);
            document.add(piePagina);

        } catch (DocumentException | IOException e) {
            e.printStackTrace();
        } finally {
            document.close();
        }
    }
}
