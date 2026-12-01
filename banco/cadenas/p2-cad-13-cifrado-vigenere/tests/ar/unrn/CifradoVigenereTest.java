package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CifradoVigenereTest {
    @Test
    @DisplayName("Cifra y descifra preservando mayúsculas y símbolos")
    void cifraYDescifra() {
        String orig = "Hola, Mundo! 123";
        String cif = CifradoVigenere.cifrar(orig, "Clave");
        assertEquals("Jzlv, Qwydj! 123", cif);
        assertEquals(orig, CifradoVigenere.descifrar(cif, "Clave"));
    }

    @Test
    @DisplayName("Soporta texto vacío")
    void textoVacio() {
        assertEquals("", CifradoVigenere.cifrar("", "ABC"));
    }

    @Test
    @DisplayName("La clave es case-insensitive")
    void claveCaseInsensitive() {
        assertEquals(
            CifradoVigenere.cifrar("PROGRAMACION", "abc"),
            CifradoVigenere.cifrar("PROGRAMACION", "ABC")
        );
    }

    @Test
    @DisplayName("Rechaza claves inválidas o entradas nulas")
    void invalidos() {
        assertThrows(IllegalArgumentException.class, () -> CifradoVigenere.cifrar("hola", ""));
        assertThrows(IllegalArgumentException.class, () -> CifradoVigenere.cifrar("hola", "ab1"));
        assertThrows(IllegalArgumentException.class, () -> CifradoVigenere.descifrar(null, "abc"));
    }
}
