package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ExportadorReporteTest {

    private final List<RegistroReporte> datos = List.of(
        new RegistroReporte("A", 10),
        new RegistroReporte("B", 20)
    );

    @Test
    @DisplayName("Exporta a CSV con cabecera, filas y pie")
    void exportaCsv() {
        ExportadorReporte exp = new ExportadorCsv();
        assertEquals("clave,valor\nA,10\nB,20\nTOTAL,2", exp.exportar(datos));
    }

    @Test
    @DisplayName("Exporta a Markdown con tabla y pie")
    void exportaMarkdown() {
        ExportadorReporte exp = new ExportadorMarkdown();
        assertEquals("| Clave | Valor |\n|---|---|\n| A | 10 |\n| B | 20 |\nTotal registros: 2", exp.exportar(datos));
    }

    @Test
    @DisplayName("Lista vacía exporta solo cabecera y pie con total 0")
    void listaVacia() {
        assertEquals("clave,valor\nTOTAL,0", new ExportadorCsv().exportar(List.of()));
    }

    @Test
    @DisplayName("Rechaza lista nula")
    void rechazaNull() {
        assertThrows(IllegalArgumentException.class, () -> new ExportadorCsv().exportar(null));
    }
}
