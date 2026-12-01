package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

class LectorPropiedadesTest {
    @Test
    @DisplayName("Lee propiedades existentes y valores por defecto")
    void lecturaNormal(@TempDir Path tempDir) throws Exception {
        Path cfg = tempDir.resolve("app.properties");
        Files.writeString(cfg, "app.nombre=Deckard\napp.puerto=8080\napp.debug=TRUE\n");
        LectorPropiedades lector = new LectorPropiedades(cfg);

        assertEquals("Deckard", lector.texto("app.nombre", "X"));
        assertEquals("X", lector.texto("inexistente", "X"));
        assertEquals(8080, lector.entero("app.puerto", 80));
        assertEquals(80, lector.entero("otro.puerto", 80));
        assertTrue(lector.booleano("app.debug", false));
        assertFalse(lector.booleano("otro.flag", false));
    }

    @Test
    @DisplayName("Falla ante tipos inválidos")
    void tiposInvalidos(@TempDir Path tempDir) throws Exception {
        Path cfg = tempDir.resolve("bad.properties");
        Files.writeString(cfg, "puerto=abc\nflag=si\n");
        LectorPropiedades lector = new LectorPropiedades(cfg);

        assertThrows(IllegalArgumentException.class, () -> lector.entero("puerto", 80));
        assertThrows(IllegalArgumentException.class, () -> lector.booleano("flag", false));
    }

    @Test
    @DisplayName("Lanza UncheckedIOException si el archivo no existe")
    void archivoInexistente(@TempDir Path tempDir) {
        assertThrows(UncheckedIOException.class, () -> new LectorPropiedades(tempDir.resolve("no.properties")));
    }

    @Test
    @DisplayName("Rechaza archivo nulo o clave inválida")
    void argumentosInvalidos(@TempDir Path tempDir) throws Exception {
        assertThrows(IllegalArgumentException.class, () -> new LectorPropiedades(null));
        Path cfg = tempDir.resolve("vacio.properties");
        Files.writeString(cfg, "");
        LectorPropiedades lector = new LectorPropiedades(cfg);
        assertThrows(IllegalArgumentException.class, () -> lector.texto("  ", "a"));
    }
}
