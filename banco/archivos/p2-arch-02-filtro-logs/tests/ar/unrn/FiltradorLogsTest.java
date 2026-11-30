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

class FiltradorLogsTest {
    @Test
    @DisplayName("Filtra líneas del nivel indicado y retorna cantidad")
    void filtraNivel(@TempDir Path tempDir) throws IOException {
        Path origen = tempDir.resolve("app.log");
        Path destino = tempDir.resolve("errors.log");
        Files.writeString(origen,
            "[INFO] Inicio\n[ERROR] Falla disco\n[warn] Poco espacio\n[error] Timeout\n",
            StandardCharsets.UTF_8);
        int n = FiltradorLogs.filtrarPorNivel(origen, destino, "error");
        assertEquals(2, n);
        assertEquals(List.of("[ERROR] Falla disco", "[error] Timeout"),
            Files.readAllLines(destino, StandardCharsets.UTF_8));
    }

    @Test
    @DisplayName("Si no hay coincidencias genera archivo vacío y retorna 0")
    void sinCoincidencias(@TempDir Path tempDir) throws IOException {
        Path origen = tempDir.resolve("app.log");
        Path destino = tempDir.resolve("debug.log");
        Files.writeString(origen, "[INFO] Ok\n", StandardCharsets.UTF_8);
        assertEquals(0, FiltradorLogs.filtrarPorNivel(origen, destino, "DEBUG"));
        assertTrue(Files.readAllLines(destino, StandardCharsets.UTF_8).isEmpty());
    }

    @Test
    @DisplayName("Lanza IOException si origen no existe")
    void origenInexistente(@TempDir Path tempDir) {
        assertThrows(IOException.class, () ->
            FiltradorLogs.filtrarPorNivel(tempDir.resolve("no.log"), tempDir.resolve("out.log"), "INFO"));
    }

    @Test
    @DisplayName("Rechaza parámetros nulos o nivel vacío")
    void parametrosInvalidos(@TempDir Path tempDir) {
        assertThrows(IllegalArgumentException.class, () ->
            FiltradorLogs.filtrarPorNivel(null, tempDir.resolve("out.log"), "INFO"));
        assertThrows(IllegalArgumentException.class, () ->
            FiltradorLogs.filtrarPorNivel(tempDir.resolve("in.log"), tempDir.resolve("out.log"), " "));
    }
}
