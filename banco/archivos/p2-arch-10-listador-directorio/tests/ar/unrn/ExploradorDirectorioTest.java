package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class ExploradorDirectorioTest {
    @Test
    @DisplayName("Lista archivos por extensión ordenados alfabéticamente e ignora subdirectorios")
    void listaPorExtension(@TempDir Path tempDir) throws IOException {
        Files.writeString(tempDir.resolve("b.java"), "class B {}");
        Files.writeString(tempDir.resolve("a.JAVA"), "class A {}");
        Files.writeString(tempDir.resolve("nota.txt"), "hola");
        Files.createDirectory(tempDir.resolve("sub.java"));
        assertEquals(List.of("a.JAVA", "b.java"), ExploradorDirectorio.listarPorExtension(tempDir, "java"));
    }

    @Test
    @DisplayName("Calcula tamaño total de archivos regulares directos")
    void tamanoTotal(@TempDir Path tempDir) throws IOException {
        Files.write(tempDir.resolve("a.bin"), new byte[]{1, 2, 3});
        Files.write(tempDir.resolve("b.bin"), new byte[]{4, 5});
        assertEquals(5L, ExploradorDirectorio.tamanoTotalBytes(tempDir));
    }

    @Test
    @DisplayName("Directorio vacío retorna lista vacía y tamaño 0")
    void directorioVacio(@TempDir Path tempDir) throws IOException {
        assertTrue(ExploradorDirectorio.listarPorExtension(tempDir, ".txt").isEmpty());
        assertEquals(0L, ExploradorDirectorio.tamanoTotalBytes(tempDir));
    }

    @Test
    @DisplayName("Rechaza rutas que no son directorios")
    void noEsDirectorio(@TempDir Path tempDir) throws IOException {
        Path f = tempDir.resolve("archivo.txt");
        Files.writeString(f, "x");
        assertThrows(IllegalArgumentException.class, () -> ExploradorDirectorio.listarPorExtension(f, "txt"));
        assertThrows(IllegalArgumentException.class, () -> ExploradorDirectorio.tamanoTotalBytes(null));
    }
}
