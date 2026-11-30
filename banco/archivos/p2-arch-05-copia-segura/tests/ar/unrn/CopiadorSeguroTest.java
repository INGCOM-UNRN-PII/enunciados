package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.FileAlreadyExistsException;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import static org.junit.jupiter.api.Assertions.*;

class CopiadorSeguroTest {
    @Test
    @DisplayName("Copia archivo creando directorios padre faltantes")
    void copiaCreandoPadres(@TempDir Path tempDir) throws IOException {
        Path origen = tempDir.resolve("a.txt");
        Path destino = tempDir.resolve("sub/dir/b.txt");
        Files.writeString(origen, "Contenido", StandardCharsets.UTF_8);
        CopiadorSeguro.copiarSinSobrescribir(origen, destino);
        assertEquals("Contenido", Files.readString(destino, StandardCharsets.UTF_8));
    }

    @Test
    @DisplayName("Lanza FileAlreadyExistsException si el destino ya existe")
    void destinoExistente(@TempDir Path tempDir) throws IOException {
        Path origen = tempDir.resolve("a.txt");
        Path destino = tempDir.resolve("b.txt");
        Files.writeString(origen, "A", StandardCharsets.UTF_8);
        Files.writeString(destino, "B", StandardCharsets.UTF_8);
        assertThrows(FileAlreadyExistsException.class, () -> CopiadorSeguro.copiarSinSobrescribir(origen, destino));
    }

    @Test
    @DisplayName("Lanza NoSuchFileException si origen no existe")
    void origenInexistente(@TempDir Path tempDir) {
        assertThrows(NoSuchFileException.class,
            () -> CopiadorSeguro.copiarSinSobrescribir(tempDir.resolve("no.txt"), tempDir.resolve("b.txt")));
    }

    @Test
    @DisplayName("Rechaza rutas nulas")
    void rutasNulas(@TempDir Path tempDir) {
        assertThrows(IllegalArgumentException.class,
            () -> CopiadorSeguro.copiarSinSobrescribir(null, tempDir.resolve("b.txt")));
    }
}
