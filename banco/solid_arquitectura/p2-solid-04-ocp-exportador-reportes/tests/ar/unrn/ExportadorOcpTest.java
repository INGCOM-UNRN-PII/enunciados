package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class ExportadorOcpTest {
    private final ReporteVentas reporte = new ReporteVentas("Mayo", List.of(
            new FilaReporte("Libros", 120.5),
            new FilaReporte("Cuadernos", 79.5)
    ));

    @Test
    @DisplayName("Exporta a CSV correctamente")
    void exportaCsv() {
        ServicioReportes srv = new ServicioReportes(List.of(new ExportadorCsv()));
        assertEquals("concepto,monto\nLibros,120.50\nCuadernos,79.50", srv.exportar(reporte, "CSV"));
    }

    @Test
    @DisplayName("Exporta a TXT y JSON")
    void exportaTxtYJson() {
        ServicioReportes srv = new ServicioReportes(List.of(new ExportadorTexto(), new ExportadorJson()));
        String txt = srv.exportar(reporte, "txt");
        assertTrue(txt.contains("Total: 200.00"));
        String json = srv.exportar(reporte, "json");
        assertTrue(json.contains("\"total\":200.00"));
    }

    @Test
    @DisplayName("Admite formato nuevo sin modificar ServicioReportes")
    void formatoCustom() {
        ExportadorReporte xml = new ExportadorReporte() {
            public String formato() { return "xml"; }
            public String exportar(ReporteVentas r) { return "<reporte>" + r.titulo() + "</reporte>"; }
        };
        ServicioReportes srv = new ServicioReportes(List.of(xml));
        assertEquals("<reporte>Mayo</reporte>", srv.exportar(reporte, "xml"));
    }

    @Test
    @DisplayName("Lanza excepción si el formato no existe")
    void formatoDesconocido() {
        ServicioReportes srv = new ServicioReportes(List.of(new ExportadorCsv()));
        assertThrows(IllegalArgumentException.class, () -> srv.exportar(reporte, "pdf"));
    }
}
