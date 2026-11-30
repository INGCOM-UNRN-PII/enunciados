package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class ProcesadorNotasTest {
    @Test
    @DisplayName("Calcula promedio y exporta aprobados")
    void promedioYAprobados(@TempDir Path tempDir) throws IOException {
        Path in = tempDir.resolve("notas.tsv");
        Path out = tempDir.resolve("aprobados.tsv");
        Files.writeString(in, "101\tAna\t8.0\n102\tLuis\t4.0\n103\tSol\t6.0\n", StandardCharsets.UTF_8);
        assertEquals(6.0, ProcesadorNotas.promedioGeneral(in), 1e-6);
        assertEquals(2, ProcesadorNotas.exportarAprobados(in, out));
        assertEquals(List.of("101\tAna\t8.0", "103\tSol\t6.0"), Files.readAllLines(out, StandardCharsets.UTF_8));
    }

    @Test
    @DisplayName("Archivo vacío retorna promedio 0.0")
    void archivoVacio(@TempDir Path tempDir) throws IOException {
        Path in = tempDir.resolve("vacio.tsv");
        Files.writeString(in, "", StandardCharsets.UTF_8);
        assertEquals(0.0, ProcesadorNotas.promedioGeneral(in), 1e-6);
    }

    @Test
    @DisplayName("Rechaza notas fuera de [0, 10]")
    void notaFueraDeRango(@TempDir Path tempDir) throws IOException {
        Path in = tempDir.resolve("malo.tsv");
        Files.writeString(in, "101\tAna\t11.0\n", StandardCharsets.UTF_8);
        assertThrows(IllegalArgumentException.class, () -> ProcesadorNotas.promedioGeneral(in));
    }

    @Test
    @DisplayName("Rechaza líneas con columnas faltantes")
    void columnasFaltantes(@TempDir Path tempDir) throws IOException {
        Path in = tempDir.resolve("malo.tsv");
        Files.writeString(in, "101\tAna\n", StandardCharsets.UTF_8);
        assertThrows(IllegalArgumentException.class, () -> ProcesadorNotas.promedioGeneral(in));
    }
}
