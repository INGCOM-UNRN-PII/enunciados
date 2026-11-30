package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import java.io.IOException;
import java.nio.file.Path;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class LoggerArchivoTest {
    @Test
    @DisplayName("Agrega líneas en modo append y lee las últimas N")
    void registrarYLeer(@TempDir Path tempDir) throws IOException {
        Path log = tempDir.resolve("eventos.log");
        LoggerArchivo.registrar(log, "e1");
        LoggerArchivo.registrar(log, "e2");
        LoggerArchivo.registrar(log, "e3");
        assertEquals(List.of("e2", "e3"), LoggerArchivo.leerUltimas(log, 2));
        assertEquals(List.of("e1", "e2", "e3"), LoggerArchivo.leerUltimas(log, 10));
    }

    @Test
    @DisplayName("Retorna lista vacía si archivo no existe o n es 0")
    void inexistenteOCero(@TempDir Path tempDir) throws IOException {
        Path log = tempDir.resolve("no.log");
        assertTrue(LoggerArchivo.leerUltimas(log, 5).isEmpty());
        LoggerArchivo.registrar(log, "e1");
        assertTrue(LoggerArchivo.leerUltimas(log, 0).isEmpty());
    }

    @Test
    @DisplayName("Rechaza mensaje nulo o n negativo")
    void parametrosInvalidos(@TempDir Path tempDir) {
        Path log = tempDir.resolve("eventos.log");
        assertThrows(IllegalArgumentException.class, () -> LoggerArchivo.registrar(log, null));
        assertThrows(IllegalArgumentException.class, () -> LoggerArchivo.leerUltimas(log, -1));
    }

    @Test
    @DisplayName("Rechaza ruta nula")
    void rutaNula() {
        assertThrows(IllegalArgumentException.class, () -> LoggerArchivo.registrar(null, "hola"));
    }
}
