package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import static org.junit.jupiter.api.Assertions.*;

class SincronizadorDirectorioTest {
    @Test
    @DisplayName("Copia solo archivos nuevos sin sobrescribir existentes")
    void copiaSoloNuevos(@TempDir Path tempDir) throws IOException {
        Path origen = tempDir.resolve("origen");
        Path destino = tempDir.resolve("destino");
        Files.createDirectory(origen);
        Files.createDirectory(destino);
        Files.writeString(origen.resolve("a.txt"), "nuevoA");
        Files.writeString(origen.resolve("b.txt"), "nuevoB");
        Files.writeString(destino.resolve("a.txt"), "viejoA");

        assertEquals(1, SincronizadorDirectorio.copiarNuevos(origen, destino));
        assertEquals("viejoA", Files.readString(destino.resolve("a.txt")));
        assertEquals("nuevoB", Files.readString(destino.resolve("b.txt")));
    }

    @Test
    @DisplayName("Crea directorio destino si no existe")
    void creaDestino(@TempDir Path tempDir) throws IOException {
        Path origen = tempDir.resolve("origen");
        Path destino = tempDir.resolve("backup/nuevo");
        Files.createDirectory(origen);
        Files.writeString(origen.resolve("x.txt"), "data");
        assertEquals(1, SincronizadorDirectorio.copiarNuevos(origen, destino));
        assertEquals("data", Files.readString(destino.resolve("x.txt")));
    }

    @Test
    @DisplayName("Ignora subdirectorios en el origen")
    void ignoraSubdirectorios(@TempDir Path tempDir) throws IOException {
        Path origen = tempDir.resolve("origen");
        Path destino = tempDir.resolve("destino");
        Files.createDirectory(origen);
        Files.createDirectory(origen.resolve("subdir"));
        assertEquals(0, SincronizadorDirectorio.copiarNuevos(origen, destino));
    }

    @Test
    @DisplayName("Rechaza origen inexistente o destino archivo")
    void argumentosInvalidos(@TempDir Path tempDir) throws IOException {
        Path archivo = tempDir.resolve("file.txt");
        Files.writeString(archivo, "x");
        Path origen = tempDir.resolve("origen");
        Files.createDirectory(origen);
        assertThrows(IllegalArgumentException.class,
            () -> SincronizadorDirectorio.copiarNuevos(tempDir.resolve("no"), tempDir.resolve("d")));
        assertThrows(IllegalArgumentException.class,
            () -> SincronizadorDirectorio.copiarNuevos(origen, archivo));
    }
}
