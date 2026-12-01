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

class ParticionadorArchivoTest {

    @TempDir
    Path tempDir;

    @Test
    @DisplayName("Divide un archivo de 5 líneas en partes de 2 líneas")
    void divideEnPartes() throws IOException {
        Path origen = tempDir.resolve("datos.txt");
        Files.write(origen, List.of("L1", "L2", "L3", "L4", "L5"));
        Path salida = tempDir.resolve("out");

        List<Path> partes = new ParticionadorArchivo().particionar(origen, salida, 2);
        assertEquals(3, partes.size());
        assertEquals("parte-001.txt", partes.get(0).getFileName().toString());
        assertEquals(List.of("L1", "L2"), Files.readAllLines(partes.get(0)));
        assertEquals(List.of("L3", "L4"), Files.readAllLines(partes.get(1)));
        assertEquals(List.of("L5"), Files.readAllLines(partes.get(2)));
    }

    @Test
    @DisplayName("Archivo vacío no genera partes")
    void archivoVacio() throws IOException {
        Path origen = tempDir.resolve("vacio.txt");
        Files.writeString(origen, "");
        List<Path> partes = new ParticionadorArchivo().particionar(origen, tempDir.resolve("out"), 3);
        assertTrue(partes.isEmpty());
    }

    @Test
    @DisplayName("Lanza NoSuchFileException si origen no existe")
    void origenInexistente() {
        assertThrows(NoSuchFileException.class,
                () -> new ParticionadorArchivo().particionar(tempDir.resolve("no.txt"), tempDir, 2));
    }

    @Test
    @DisplayName("Valida maxLineasPorParte >= 1 y rutas no nulas")
    void precondiciones() {
        assertThrows(IllegalArgumentException.class,
                () -> new ParticionadorArchivo().particionar(tempDir.resolve("a.txt"), tempDir, 0));
        assertThrows(IllegalArgumentException.class,
                () -> new ParticionadorArchivo().particionar(null, tempDir, 1));
    }
}
