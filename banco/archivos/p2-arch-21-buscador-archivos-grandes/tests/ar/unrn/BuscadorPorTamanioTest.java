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

class BuscadorPorTamanioTest {

    @TempDir
    Path tempDir;

    @Test
    @DisplayName("Filtra por tamaño mínimo y ordena descendentemente")
    void filtraYOrdena() throws IOException {
        Files.write(tempDir.resolve("chico.txt"), new byte[5]);
        Files.write(tempDir.resolve("mediano.txt"), new byte[10]);
        Path sub = Files.createDirectory(tempDir.resolve("sub"));
        Files.write(sub.resolve("grande.bin"), new byte[25]);

        List<ArchivoTamano> res = new BuscadorPorTamanio().buscar(tempDir, 10);
        assertEquals(2, res.size());
        assertEquals(Path.of("sub/grande.bin"), res.get(0).rutaRelativa());
        assertEquals(25L, res.get(0).bytes());
        assertEquals(Path.of("mediano.txt"), res.get(1).rutaRelativa());
    }

    @Test
    @DisplayName("Devuelve lista vacía si ninguno supera el mínimo")
    void sinCoincidencias() throws IOException {
        Files.write(tempDir.resolve("a.txt"), new byte[3]);
        assertTrue(new BuscadorPorTamanio().buscar(tempDir, 100).isEmpty());
    }

    @Test
    @DisplayName("Lanza NoSuchFileException si el directorio no existe")
    void directorioInexistente() {
        assertThrows(NoSuchFileException.class,
                () -> new BuscadorPorTamanio().buscar(tempDir.resolve("nope"), 0));
    }

    @Test
    @DisplayName("Rechaza minBytes negativo o raíz nula")
    void precondiciones() {
        assertThrows(IllegalArgumentException.class, () -> new BuscadorPorTamanio().buscar(tempDir, -1));
        assertThrows(IllegalArgumentException.class, () -> new BuscadorPorTamanio().buscar(null, 0));
    }
}
