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

class BuscadorEnArchivoTest {
    @Test
    @DisplayName("Busca respetando mayúsculas/minúsculas")
    void buscaSensible(@TempDir Path tempDir) throws IOException {
        Path f = tempDir.resolve("notas.txt");
        Files.writeString(f, "Java 24\npython 3\njava ee\n", StandardCharsets.UTF_8);
        assertEquals(List.of("1: Java 24"), BuscadorEnArchivo.buscarLineas(f, "Java", false));
    }

    @Test
    @DisplayName("Busca ignorando mayúsculas/minúsculas")
    void buscaInsensible(@TempDir Path tempDir) throws IOException {
        Path f = tempDir.resolve("notas.txt");
        Files.writeString(f, "Java 24\npython 3\njava ee\n", StandardCharsets.UTF_8);
        assertEquals(List.of("1: Java 24", "3: java ee"), BuscadorEnArchivo.buscarLineas(f, "JAVA", true));
    }

    @Test
    @DisplayName("Retorna lista vacía si no hay coincidencias")
    void sinCoincidencias(@TempDir Path tempDir) throws IOException {
        Path f = tempDir.resolve("notas.txt");
        Files.writeString(f, "Hola\n", StandardCharsets.UTF_8);
        assertTrue(BuscadorEnArchivo.buscarLineas(f, "xyz", true).isEmpty());
    }

    @Test
    @DisplayName("Rechaza subcadena vacía o archivo nulo")
    void parametrosInvalidos(@TempDir Path tempDir) {
        Path f = tempDir.resolve("notas.txt");
        assertThrows(IllegalArgumentException.class, () -> BuscadorEnArchivo.buscarLineas(f, "", true));
        assertThrows(IllegalArgumentException.class, () -> BuscadorEnArchivo.buscarLineas(null, "a", true));
    }
}
