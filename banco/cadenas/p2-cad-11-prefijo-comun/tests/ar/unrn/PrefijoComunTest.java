package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PrefijoComunTest {
    @Test
    @DisplayName("Encuentra prefijo común más largo")
    void prefijo() {
        assertEquals("fl", PrefijoComun.prefijoComunMasLargo(new String[]{"flor", "flujo", "flauta"}));
        assertEquals("", PrefijoComun.prefijoComunMasLargo(new String[]{"perro", "gato"}));
        assertEquals("", PrefijoComun.prefijoComunMasLargo(new String[]{}));
    }

    @Test
    @DisplayName("Encuentra subcadena común contigua más larga")
    void subcadena() {
        assertEquals("grama", PrefijoComun.subcadenaComunMasLarga("programacion", "diagrama"));
        assertEquals("", PrefijoComun.subcadenaComunMasLarga("abc", "xyz"));
    }

    @Test
    @DisplayName("En empate de subcadena elige la primera en a")
    void empateSubcadena() {
        assertEquals("ab", PrefijoComun.subcadenaComunMasLarga("abXXcd", "cdYYab"));
    }

    @Test
    @DisplayName("Rechaza entradas nulas")
    void nulos() {
        assertThrows(IllegalArgumentException.class, () -> PrefijoComun.prefijoComunMasLargo(null));
        assertThrows(IllegalArgumentException.class, () -> PrefijoComun.prefijoComunMasLargo(new String[]{"a", null}));
        assertThrows(IllegalArgumentException.class, () -> PrefijoComun.subcadenaComunMasLarga(null, "a"));
    }
}
