package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class CacheLruTest {

    @Test
    @DisplayName("Desaloja la entrada menos recientemente usada al superar capacidad")
    void desalojaLru() {
        CacheLru<String, Integer> cache = new CacheLru<>(2);
        cache.poner("A", 1);
        cache.poner("B", 2);
        // Acceder a A vuelve a B la menos recientemente usada
        assertEquals(Optional.of(1), cache.obtener("A"));
        cache.poner("C", 3);

        assertAll(
            () -> assertEquals(2, cache.tamanio()),
            () -> assertEquals(Optional.of(1), cache.obtener("A")),
            () -> assertEquals(Optional.empty(), cache.obtener("B")),
            () -> assertEquals(Optional.of(3), cache.obtener("C"))
        );
    }

    @Test
    @DisplayName("Sobrescribir una clave existente actualiza valor sin desalojar")
    void sobrescribirNoDesaloja() {
        CacheLru<String, Integer> cache = new CacheLru<>(2);
        cache.poner("A", 1);
        cache.poner("B", 2);
        cache.poner("A", 10);
        assertEquals(2, cache.tamanio());
        assertEquals(Optional.of(10), cache.obtener("A"));
    }

    @Test
    @DisplayName("Rechaza capacidad menor a 1")
    void capacidadInvalida() {
        assertThrows(IllegalArgumentException.class, () -> new CacheLru<>(0));
    }

    @Test
    @DisplayName("Rechaza claves o valores nulos")
    void rechazaNulos() {
        CacheLru<String, Integer> cache = new CacheLru<>(2);
        assertThrows(NullPointerException.class, () -> cache.poner(null, 1));
        assertThrows(NullPointerException.class, () -> cache.poner("A", null));
    }
}
