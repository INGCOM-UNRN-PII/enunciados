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

class MezcladorOrdenadoTest {

    @TempDir
    Path tempDir;

    @Test
    @DisplayName("Mezcla dos archivos ordenados conservando duplicados cuando deduplicar=false")
    void mezclaConDuplicados() throws IOException {
        Path a = tempDir.resolve("a.txt");
        Path b = tempDir.resolve("b.txt");
        Path out = tempDir.resolve("out.txt");
        Files.write(a, List.of("ana", "carlos", "luis"));
        Files.write(b, List.of("bruno", "carlos", "zoe"));

        int n = new MezcladorOrdenado().mezclar(a, b, out, false);
        assertEquals(6, n);
        assertEquals(List.of("ana", "bruno", "carlos", "carlos", "luis", "zoe"), Files.readAllLines(out));
    }

    @Test
    @DisplayName("Elimina duplicados cuando deduplicar=true")
    void mezclaSinDuplicados() throws IOException {
        Path a = tempDir.resolve("a.txt");
        Path b = tempDir.resolve("b.txt");
        Path out = tempDir.resolve("out.txt");
        Files.write(a, List.of("a", "b", "b"));
        Files.write(b, List.of("b", "c"));

        int n = new MezcladorOrdenado().mezclar(a, b, out, true);
        assertEquals(3, n);
        assertEquals(List.of("a", "b", "c"), Files.readAllLines(out));
    }

    @Test
    @DisplayName("Maneja un archivo vacío")
    void archivoVacio() throws IOException {
        Path a = tempDir.resolve("a.txt");
        Path b = tempDir.resolve("b.txt");
        Path out = tempDir.resolve("out.txt");
        Files.writeString(a, "");
        Files.write(b, List.of("x", "y"));

        int n = new MezcladorOrdenado().mezclar(a, b, out, true);
        assertEquals(2, n);
        assertEquals(List.of("x", "y"), Files.readAllLines(out));
    }

    @Test
    @DisplayName("Lanza NoSuchFileException si falta una entrada")
    void entradaInexistente() throws IOException {
        Path a = tempDir.resolve("no.txt");
        Path b = tempDir.resolve("b.txt");
        Files.writeString(b, "x");
        assertThrows(NoSuchFileException.class,
                () -> new MezcladorOrdenado().mezclar(a, b, tempDir.resolve("out.txt"), false));
    }
}
