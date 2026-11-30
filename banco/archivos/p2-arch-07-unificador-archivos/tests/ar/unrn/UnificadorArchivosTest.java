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

class UnificadorArchivosTest {
    @Test
    @DisplayName("Unifica múltiples archivos preservando orden")
    void unifica(@TempDir Path tempDir) throws IOException {
        Path a = tempDir.resolve("a.txt");
        Path b = tempDir.resolve("b.txt");
        Path out = tempDir.resolve("out.txt");
        Files.writeString(a, "uno\ndos\n", StandardCharsets.UTF_8);
        Files.writeString(b, "tres\n", StandardCharsets.UTF_8);
        assertEquals(3, UnificadorArchivos.unificar(List.of(a, b), out));
        assertEquals(List.of("uno", "dos", "tres"), Files.readAllLines(out, StandardCharsets.UTF_8));
    }

    @Test
    @DisplayName("Lista vacía de orígenes crea archivo vacío y retorna 0")
    void listaVacia(@TempDir Path tempDir) throws IOException {
        Path out = tempDir.resolve("out.txt");
        assertEquals(0, UnificadorArchivos.unificar(List.of(), out));
        assertTrue(Files.exists(out));
    }

    @Test
    @DisplayName("Lanza IOException si algún origen no existe")
    void origenInexistente(@TempDir Path tempDir) {
        assertThrows(IOException.class, () ->
            UnificadorArchivos.unificar(List.of(tempDir.resolve("no.txt")), tempDir.resolve("out.txt")));
    }

    @Test
    @DisplayName("Rechaza argumentos nulos")
    void nulos(@TempDir Path tempDir) {
        assertThrows(IllegalArgumentException.class, () -> UnificadorArchivos.unificar(null, tempDir.resolve("o.txt")));
    }
}
