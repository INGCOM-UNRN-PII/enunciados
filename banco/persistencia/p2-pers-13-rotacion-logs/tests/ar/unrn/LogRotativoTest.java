package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import static org.junit.jupiter.api.Assertions.*;

class LogRotativoTest {

    @Test
    @DisplayName("Rota archivos cuando supera maxBytes respetando límite maxBackups")
    void rotacionPorTamanio(@TempDir Path tempDir) throws IOException {
        Path base = tempDir.resolve("app.log");
        LogRotativo log = new LogRotativo(base, 20, 2);

        log.escribir("1234567890"); // ~11 bytes
        log.escribir("abcdefghij"); // superaría 20 -> rota a .1
        log.escribir("klmnopqrst"); // superaría 20 -> .1 pasa a .2, actual a .1
        log.escribir("uvwxyz1234"); // superaría 20 -> .2 se descarta

        assertTrue(Files.exists(base));
        assertTrue(Files.exists(tempDir.resolve("app.log.1")));
        assertTrue(Files.exists(tempDir.resolve("app.log.2")));
        assertFalse(Files.exists(tempDir.resolve("app.log.3")));
        assertEquals("uvwxyz1234\n", Files.readString(base).replace("\r\n", "\n"));
        assertEquals("klmnopqrst\n", Files.readString(tempDir.resolve("app.log.1")).replace("\r\n", "\n"));
        assertEquals("abcdefghij\n", Files.readString(tempDir.resolve("app.log.2")).replace("\r\n", "\n"));
    }

    @Test
    @DisplayName("Mantiene múltiples líneas en el mismo archivo mientras no supere maxBytes")
    void sinRotarMientrasEntra(@TempDir Path tempDir) throws IOException {
        Path base = tempDir.resolve("small.log");
        LogRotativo log = new LogRotativo(base, 100, 2);
        log.escribir("uno");
        log.escribir("dos");

        assertFalse(Files.exists(tempDir.resolve("small.log.1")));
        assertEquals(2, Files.readAllLines(base).size());
    }

    @Test
    @DisplayName("Valida parámetros de constructor y línea vacía")
    void validaciones(@TempDir Path tempDir) {
        Path base = tempDir.resolve("x.log");
        assertThrows(IllegalArgumentException.class, () -> new LogRotativo(null, 10, 1));
        assertThrows(IllegalArgumentException.class, () -> new LogRotativo(base, 0, 1));
        assertThrows(IllegalArgumentException.class, () -> new LogRotativo(base, 10, 0));

        LogRotativo log = new LogRotativo(base, 50, 1);
        assertThrows(IllegalArgumentException.class, () -> log.escribir("  "));
        assertThrows(IllegalArgumentException.class, () -> log.escribir(null));
    }

    @Test
    @DisplayName("Crea directorios padres si no existen")
    void creaDirectorios(@TempDir Path tempDir) {
        Path base = tempDir.resolve("logs/sub/app.log");
        LogRotativo log = new LogRotativo(base, 50, 1);
        log.escribir("hola");
        assertTrue(Files.exists(base));
    }
}
