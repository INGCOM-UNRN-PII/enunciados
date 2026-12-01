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

class CompactadorEspaciosTest {

    @TempDir
    Path tempDir;

    @Test
    @DisplayName("Compacta espacios y tabs internos y omite líneas vacías")
    void compactaYOmitirVacias() throws IOException {
        Path in = tempDir.resolve("in.txt");
        Path out = tempDir.resolve("out.txt");
        Files.writeString(in, "  hola   \t  mundo  \n   \n\tchau   ahora\n");

        int n = new CompactadorEspacios().compactar(in, out, true);
        assertEquals(2, n);
        assertEquals(List.of("hola mundo", "chau ahora"), Files.readAllLines(out));
    }

    @Test
    @DisplayName("Conserva líneas vacías cuando omitirVacias=false")
    void conservaVacias() throws IOException {
        Path in = tempDir.resolve("in.txt");
        Path out = tempDir.resolve("out.txt");
        Files.writeString(in, "  uno  \n   \n  dos  \n");

        int n = new CompactadorEspacios().compactar(in, out, false);
        assertEquals(3, n);
        assertEquals(List.of("uno", "", "dos"), Files.readAllLines(out));
    }

    @Test
    @DisplayName("Lanza NoSuchFileException si origen no existe")
    void origenInexistente() {
        assertThrows(NoSuchFileException.class,
                () -> new CompactadorEspacios().compactar(tempDir.resolve("no.txt"), tempDir.resolve("out.txt"), true));
    }

    @Test
    @DisplayName("Rechaza rutas nulas")
    void rutasNulas() {
        assertThrows(IllegalArgumentException.class,
                () -> new CompactadorEspacios().compactar(null, tempDir.resolve("out.txt"), true));
    }
}
