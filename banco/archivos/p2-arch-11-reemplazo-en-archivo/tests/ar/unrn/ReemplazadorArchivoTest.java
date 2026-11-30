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

class ReemplazadorArchivoTest {
    @Test
    @DisplayName("Reemplaza ocurrencias literales y cuenta total")
    void reemplaza(@TempDir Path tempDir) throws IOException {
        Path in = tempDir.resolve("in.txt");
        Path out = tempDir.resolve("out.txt");
        Files.writeString(in, "hola foo y foo\nadios foo\n", StandardCharsets.UTF_8);
        int cant = ReemplazadorArchivo.reemplazarTexto(in, out, "foo", "bar");
        assertEquals(3, cant);
        assertEquals(List.of("hola bar y bar", "adios bar"), Files.readAllLines(out, StandardCharsets.UTF_8));
    }

    @Test
    @DisplayName("Sin coincidencias copia igual y retorna 0")
    void sinCoincidencias(@TempDir Path tempDir) throws IOException {
        Path in = tempDir.resolve("in.txt");
        Path out = tempDir.resolve("out.txt");
        Files.writeString(in, "texto\n", StandardCharsets.UTF_8);
        assertEquals(0, ReemplazadorArchivo.reemplazarTexto(in, out, "xyz", "abc"));
        assertEquals(List.of("texto"), Files.readAllLines(out, StandardCharsets.UTF_8));
    }

    @Test
    @DisplayName("Lanza IOException si origen no existe")
    void origenInexistente(@TempDir Path tempDir) {
        assertThrows(IOException.class, () ->
            ReemplazadorArchivo.reemplazarTexto(tempDir.resolve("no.txt"), tempDir.resolve("o.txt"), "a", "b"));
    }

    @Test
    @DisplayName("Rechaza buscar vacío o parámetros nulos")
    void invalidos(@TempDir Path tempDir) {
        Path f = tempDir.resolve("a.txt");
        assertThrows(IllegalArgumentException.class, () -> ReemplazadorArchivo.reemplazarTexto(f, f, "", "b"));
        assertThrows(IllegalArgumentException.class, () -> ReemplazadorArchivo.reemplazarTexto(null, f, "a", "b"));
    }
}
