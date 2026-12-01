package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ComparadorArchivosTest {

    @TempDir
    Path tempDir;

    @Test
    @DisplayName("Devuelve lista vacía para archivos idénticos")
    void archivosIdenticos() throws IOException {
        Path a = tempDir.resolve("a.txt");
        Path b = tempDir.resolve("b.txt");
        Files.writeString(a, "uno\ndos\n");
        Files.writeString(b, "uno\ndos\n");

        assertTrue(new ComparadorArchivos().comparar(a, b).isEmpty());
    }

    @Test
    @DisplayName("Detecta líneas modificadas y líneas extra al final")
    void detectaDiferenciasYLongitud() throws IOException {
        Path a = tempDir.resolve("a.txt");
        Path b = tempDir.resolve("b.txt");
        Files.writeString(a, "uno\ndos\n");
        Files.writeString(b, "uno\nDOS\ntres\n");

        List<DiferenciaLinea> diffs = new ComparadorArchivos().comparar(a, b);
        assertEquals(2, diffs.size());
        assertEquals(2, diffs.get(0).numeroLinea());
        assertEquals("dos", diffs.get(0).lineaIzquierda());
        assertEquals("DOS", diffs.get(0).lineaDerecha());

        assertEquals(3, diffs.get(1).numeroLinea());
        assertNull(diffs.get(1).lineaIzquierda());
        assertEquals("tres", diffs.get(1).lineaDerecha());
    }

    @Test
    @DisplayName("Lanza NoSuchFileException si falta algún archivo")
    void archivoInexistente() throws IOException {
        Path a = tempDir.resolve("a.txt");
        Files.writeString(a, "hola");
        Path b = tempDir.resolve("no-existe.txt");

        assertThrows(NoSuchFileException.class, () -> new ComparadorArchivos().comparar(a, b));
    }

    @Test
    @DisplayName("Rechaza rutas nulas")
    void rutasNulas() {
        assertThrows(IllegalArgumentException.class,
                () -> new ComparadorArchivos().comparar(null, tempDir.resolve("x.txt")));
    }
}
