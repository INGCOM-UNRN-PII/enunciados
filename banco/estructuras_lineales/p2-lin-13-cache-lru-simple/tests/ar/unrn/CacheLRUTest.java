package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;

class CacheLRUTest {

    @Test
    @DisplayName("Desaloja la clave menos recientemente usada al superar capacidad")
    void desalojaLru() {
        CacheLRU<String, Integer> cache = new CacheLRU<>(2);
        cache.poner("A", 1);
        cache.poner("B", 2);
        cache.poner("C", 3);

        assertFalse(cache.contiene("A"));
        assertTrue(cache.contiene("B"));
        assertTrue(cache.contiene("C"));
        assertEquals(2, cache.tamanio());
    }

    @Test
    @DisplayName("Consultar una clave con obtener() la promueve a más reciente")
    void obtenerActualizaRecencia() {
        CacheLRU<String, Integer> cache = new CacheLRU<>(2);
        cache.poner("A", 1);
        cache.poner("B", 2);
        assertEquals(Optional.of(1), cache.obtener("A"));

        cache.poner("C", 3);
        assertTrue(cache.contiene("A"));
        assertFalse(cache.contiene("B"));
        assertEquals(Optional.empty(), cache.obtener("B"));
    }

    @Test
    @DisplayName("Actualizar clave existente no incrementa tamaño y actualiza recencia")
    void actualizarClaveExistente() {
        CacheLRU<Integer, String> cache = new CacheLRU<>(2);
        cache.poner(1, "uno");
        cache.poner(2, "dos");
        cache.poner(1, "UNO");
        cache.poner(3, "tres");

        assertEquals(2, cache.tamanio());
        assertEquals(Optional.of("UNO"), cache.obtener(1));
        assertFalse(cache.contiene(2));
    }

    @Test
    @DisplayName("Valida capacidad y argumentos nulos")
    void validaciones() {
        assertThrows(IllegalArgumentException.class, () -> new CacheLRU<>(0));
        CacheLRU<String, String> cache = new CacheLRU<>(2);
        assertThrows(IllegalArgumentException.class, () -> cache.poner(null, "v"));
        assertThrows(IllegalArgumentException.class, () -> cache.poner("k", null));
    }
}
