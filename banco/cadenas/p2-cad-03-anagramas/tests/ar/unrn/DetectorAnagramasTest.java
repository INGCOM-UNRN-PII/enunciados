package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class DetectorAnagramasTest {
    @Test
    @DisplayName("Detecta anagramas ignorando mayúsculas y espacios")
    void anagramasValidos() {
        assertTrue(DetectorAnagramas.sonAnagramas("Roma", "Amor"));
        assertTrue(DetectorAnagramas.sonAnagramas("Anagrama", "a gar mana"));
    }

    @Test
    @DisplayName("Rechaza cadenas con distinta frecuencia o longitud")
    void noAnagramas() {
        assertFalse(DetectorAnagramas.sonAnagramas("casa", "casas"));
        assertFalse(DetectorAnagramas.sonAnagramas("aab", "abb"));
    }

    @Test
    @DisplayName("Rechaza nulos y cadenas vacías")
    void nulosOVacios() {
        assertFalse(DetectorAnagramas.sonAnagramas(null, "a"));
        assertFalse(DetectorAnagramas.sonAnagramas("   ", "   "));
    }

    @Test
    @DisplayName("Una misma palabra es anagrama de sí misma")
    void mismaPalabra() {
        assertTrue(DetectorAnagramas.sonAnagramas("java", "JAVA"));
    }
}
