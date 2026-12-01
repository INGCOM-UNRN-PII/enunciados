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

class NormalizadorTextoTest {

    @TempDir
    Path tempDir;

    @Test
    @DisplayName("Convierte CRLF y CR mixtos a LF")
    void convierteALf() throws IOException {
        Path in = tempDir.resolve("in.txt");
        Path out = tempDir.resolve("out.txt");
        Files.writeString(in, "a\r\nb\rc\n", StandardCharsets.UTF_8);

        new NormalizadorTexto().normalizar(in, StandardCharsets.UTF_8, out, StandardCharsets.UTF_8, FormatoSalto.LF);
        assertEquals("a\nb\nc\n", Files.readString(out, StandardCharsets.UTF_8));
    }

    @Test
    @DisplayName("Convierte LF e ISO-8859-1 a CRLF y UTF-8 preservando tildes")
    void convierteACrlfYUtf8() throws IOException {
        Path in = tempDir.resolve("latin1.txt");
        Path out = tempDir.resolve("utf8.txt");
        Files.writeString(in, "café\nárbol", StandardCharsets.ISO_8859_1);

        new NormalizadorTexto().normalizar(in, StandardCharsets.ISO_8859_1, out, StandardCharsets.UTF_8, FormatoSalto.CRLF);
        assertEquals("café\r\nárbol", Files.readString(out, StandardCharsets.UTF_8));
    }

    @Test
    @DisplayName("Lanza NoSuchFileException si origen no existe")
    void origenInexistente() {
        assertThrows(NoSuchFileException.class, () ->
                new NormalizadorTexto().normalizar(
                        tempDir.resolve("no.txt"), StandardCharsets.UTF_8,
                        tempDir.resolve("out.txt"), StandardCharsets.UTF_8, FormatoSalto.LF));
    }

    @Test
    @DisplayName("Rechaza parámetros nulos")
    void parametrosNulos() {
        assertThrows(IllegalArgumentException.class, () ->
                new NormalizadorTexto().normalizar(null, StandardCharsets.UTF_8,
                        tempDir.resolve("out.txt"), StandardCharsets.UTF_8, FormatoSalto.LF));
    }
}
