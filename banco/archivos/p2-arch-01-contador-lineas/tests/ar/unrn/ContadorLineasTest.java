package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import static org.junit.jupiter.api.Assertions.*;

class ContadorLineasTest {
    @Test
    @DisplayName("Cuenta líneas no vacías y palabras en archivo UTF-8")
    void cuentaLineasYPalabras(@TempDir Path tempDir) throws IOException {
        Path f = tempDir.resolve("texto.txt");
        Files.writeString(f, "Hola mundo\n\n   \nProgramación   Java\n", StandardCharsets.UTF_8);
        assertEquals(2, ContadorLineas.contarLineasNoVacias(f));
        assertEquals(4, ContadorLineas.contarPalabras(f));
    }

    @Test
    @DisplayName("Archivo vacío retorna 0")
    void archivoVacio(@TempDir Path tempDir) throws IOException {
        Path f = tempDir.resolve("vacio.txt");
        Files.writeString(f, "", StandardCharsets.UTF_8);
        assertEquals(0, ContadorLineas.contarLineasNoVacias(f));
        assertEquals(0, ContadorLineas.contarPalabras(f));
    }

    @Test
    @DisplayName("Lanza IOException si el archivo no existe")
    void archivoInexistente(@TempDir Path tempDir) {
        Path f = tempDir.resolve("no_existe.txt");
        assertThrows(NoSuchFileException.class, () -> ContadorLineas.contarLineasNoVacias(f));
    }

    @Test
    @DisplayName("Rechaza ruta nula")
    void rutaNula() {
        assertThrows(IllegalArgumentException.class, () -> ContadorLineas.contarPalabras(null));
    }
}
