package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class AnalizadorExtensionesTest {

    @TempDir
    Path tempDir;

    @Test
    @DisplayName("Cuenta extensiones recursivamente normalizando a minúsculas")
    void cuentaRecursivo() throws IOException {
        Files.createFile(tempDir.resolve("Main.java"));
        Files.createFile(tempDir.resolve("README"));
        Path sub = Files.createDirectory(tempDir.resolve("sub"));
        Files.createFile(sub.resolve("App.JAVA"));
        Files.createFile(sub.resolve("datos.csv"));

        Map<String, Long> res = new AnalizadorExtensiones().contarPorExtension(tempDir);
        assertEquals(2L, res.get("java"));
        assertEquals(1L, res.get("csv"));
        assertEquals(1L, res.get("sin_extension"));
    }

    @Test
    @DisplayName("Devuelve mapa vacío para directorio vacío")
    void directorioVacio() throws IOException {
        assertTrue(new AnalizadorExtensiones().contarPorExtension(tempDir).isEmpty());
    }

    @Test
    @DisplayName("Lanza NoSuchFileException si el directorio no existe")
    void directorioInexistente() {
        assertThrows(NoSuchFileException.class,
                () -> new AnalizadorExtensiones().contarPorExtension(tempDir.resolve("no-existe")));
    }

    @Test
    @DisplayName("Rechaza raíz nula")
    void raizNula() {
        assertThrows(IllegalArgumentException.class, () -> new AnalizadorExtensiones().contarPorExtension(null));
    }
}
