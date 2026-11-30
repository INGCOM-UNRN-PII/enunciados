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

class IndiceInvertidoArchivoTest {
    @Test
    @DisplayName("Genera índice ordenado alfabéticamente")
    void generaIndice(@TempDir Path tempDir) throws IOException {
        Path in = tempDir.resolve("texto.txt");
        Path out = tempDir.resolve("indice.txt");
        Files.writeString(in, "Sol, luna y sol!\nLuna.", StandardCharsets.UTF_8);
        assertEquals(3, IndiceInvertidoArchivo.generarIndice(in, out));
        assertEquals(List.of("luna: 2", "sol: 2", "y: 1"), Files.readAllLines(out, StandardCharsets.UTF_8));
    }

    @Test
    @DisplayName("Archivo sin palabras genera índice vacío y retorna 0")
    void sinPalabras(@TempDir Path tempDir) throws IOException {
        Path in = tempDir.resolve("vacio.txt");
        Path out = tempDir.resolve("indice.txt");
        Files.writeString(in, "... ---", StandardCharsets.UTF_8);
        assertEquals(0, IndiceInvertidoArchivo.generarIndice(in, out));
        assertTrue(Files.readAllLines(out, StandardCharsets.UTF_8).isEmpty());
    }

    @Test
    @DisplayName("Lanza IOException si origen no existe")
    void origenInexistente(@TempDir Path tempDir) {
        assertThrows(IOException.class, () ->
            IndiceInvertidoArchivo.generarIndice(tempDir.resolve("no.txt"), tempDir.resolve("out.txt")));
    }

    @Test
    @DisplayName("Rechaza rutas nulas")
    void rutasNulas(@TempDir Path tempDir) {
        assertThrows(IllegalArgumentException.class, () ->
            IndiceInvertidoArchivo.generarIndice(null, tempDir.resolve("out.txt")));
    }
}
