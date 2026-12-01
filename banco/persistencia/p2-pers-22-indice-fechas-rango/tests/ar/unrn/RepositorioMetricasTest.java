package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import java.io.IOException;
import java.nio.file.Path;
import java.time.LocalDate;
import static org.junit.jupiter.api.Assertions.*;

class RepositorioMetricasTest {
    @TempDir Path tempDir;

    @Test
    @DisplayName("Guarda y consulta métricas dentro del rango ordenado por fecha")
    void consultaRangoOrdenada() throws IOException {
        var repo = new RepositorioMetricasArchivo(tempDir.resolve("m.csv"));
        repo.guardar(new MetricaDiaria(LocalDate.of(2026, 5, 10), "cpu", 55.0));
        repo.guardar(new MetricaDiaria(LocalDate.of(2026, 5, 1), "cpu", 30.0));
        repo.guardar(new MetricaDiaria(LocalDate.of(2026, 5, 20), "cpu", 80.0));

        var res = repo.buscarEntre(LocalDate.of(2026, 5, 1), LocalDate.of(2026, 5, 10));
        assertEquals(2, res.size());
        assertEquals(LocalDate.of(2026, 5, 1), res.get(0).fecha());
        assertEquals(LocalDate.of(2026, 5, 10), res.get(1).fecha());
    }

    @Test
    @DisplayName("Rango invertido lanza IllegalArgumentException")
    void rangoInvertido() {
        var repo = new RepositorioMetricasArchivo(tempDir.resolve("m.csv"));
        assertThrows(IllegalArgumentException.class,
                () -> repo.buscarEntre(LocalDate.of(2026, 5, 10), LocalDate.of(2026, 5, 1)));
    }

    @Test
    @DisplayName("Archivo inexistente devuelve lista vacía")
    void archivoInexistente() throws IOException {
        var repo = new RepositorioMetricasArchivo(tempDir.resolve("no.csv"));
        assertTrue(repo.buscarEntre(LocalDate.of(2026, 1, 1), LocalDate.of(2026, 1, 31)).isEmpty());
    }

    @Test
    @DisplayName("Rechaza nombre de métrica con punto y coma")
    void rechazaSeparador() {
        var repo = new RepositorioMetricasArchivo(tempDir.resolve("m.csv"));
        assertThrows(IllegalArgumentException.class,
                () -> repo.guardar(new MetricaDiaria(LocalDate.now(), "a;b", 1.0)));
    }
}
