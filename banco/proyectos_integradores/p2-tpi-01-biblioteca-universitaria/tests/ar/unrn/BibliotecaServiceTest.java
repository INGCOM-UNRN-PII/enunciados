package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class BibliotecaServiceTest {

    @Test
    @DisplayName("Presta y devuelve en término sin multa")
    void prestamoYDevolucionEnTermino() {
        BibliotecaService bib = new BibliotecaService();
        bib.registrarLibro(new Libro("978-1", "Estructuras", 1));
        Prestamo p = bib.prestar("978-1", "L001", LocalDate.of(2026, 5, 1), 7);
        assertFalse(p.estaVencido(LocalDate.of(2026, 5, 8)));
        assertEquals(0.0, bib.devolver("978-1", "L001", LocalDate.of(2026, 5, 8)));
    }

    @Test
    @DisplayName("Calcula multa de 500 por día de atraso")
    void devolucionConMulta() {
        BibliotecaService bib = new BibliotecaService();
        bib.registrarLibro(new Libro("978-2", "Java OOP", 2));
        bib.prestar("978-2", "L002", LocalDate.of(2026, 5, 1), 5);
        double multa = bib.devolver("978-2", "L002", LocalDate.of(2026, 5, 9));
        assertEquals(1500.0, multa);
    }

    @Test
    @DisplayName("Lanza BibliotecaException ante falta de stock o préstamo duplicado")
    void erroresDeNegocio() {
        BibliotecaService bib = new BibliotecaService();
        bib.registrarLibro(new Libro("978-3", "Algoritmos", 1));
        bib.prestar("978-3", "L001", LocalDate.of(2026, 5, 1), 5);
        assertThrows(BibliotecaException.class, () -> bib.prestar("978-3", "L002", LocalDate.of(2026, 5, 2), 5));
        assertThrows(BibliotecaException.class, () -> bib.devolver("978-3", "L999", LocalDate.of(2026, 5, 2)));
    }

    @Test
    @DisplayName("Exporta préstamos activos a CSV en directorio temporal")
    void exportarCsv(@TempDir Path tempDir) throws IOException {
        BibliotecaService bib = new BibliotecaService();
        bib.registrarLibro(new Libro("978-4", "Patrones", 2));
        bib.prestar("978-4", "L010", LocalDate.of(2026, 6, 1), 10);
        Path csv = tempDir.resolve("prestamos.csv");
        bib.exportarPrestamosActivosCsv(csv);
        List<String> lineas = Files.readAllLines(csv);
        assertEquals(2, lineas.size());
        assertEquals("isbn,legajo,fechaPrestamo,fechaVencimiento", lineas.get(0));
        assertEquals("978-4,L010,2026-06-01,2026-06-11", lineas.get(1));
    }
}
