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

class ValidadorCsvTest {
    @Test
    @DisplayName("Detecta números de línea con cantidad incorrecta de columnas")
    void detectaLineasInvalidas(@TempDir Path tempDir) throws IOException {
        Path csv = tempDir.resolve("datos.csv");
        Files.writeString(csv, "a,b,c\n1,2\n\n3,4,5,6\n7,8,9\n", StandardCharsets.UTF_8);
        assertEquals(List.of(2, 4), ValidadorCsv.validarColumnas(csv, 3));
    }

    @Test
    @DisplayName("Retorna lista vacía si todas las líneas son válidas")
    void todoValido(@TempDir Path tempDir) throws IOException {
        Path csv = tempDir.resolve("ok.csv");
        Files.writeString(csv, "a,b\n1,2\n", StandardCharsets.UTF_8);
        assertTrue(ValidadorCsv.validarColumnas(csv, 2).isEmpty());
    }

    @Test
    @DisplayName("Lanza IOException si el archivo no existe")
    void archivoInexistente(@TempDir Path tempDir) {
        assertThrows(IOException.class, () -> ValidadorCsv.validarColumnas(tempDir.resolve("no.csv"), 2));
    }

    @Test
    @DisplayName("Rechaza columnas esperadas <= 0 o ruta nula")
    void parametrosInvalidos(@TempDir Path tempDir) {
        assertThrows(IllegalArgumentException.class, () -> ValidadorCsv.validarColumnas(tempDir.resolve("a.csv"), 0));
        assertThrows(IllegalArgumentException.class, () -> ValidadorCsv.validarColumnas(null, 2));
    }
}
