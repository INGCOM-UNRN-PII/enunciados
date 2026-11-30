package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;

class TablaHashEncadenadaTest {

    @Test
    @DisplayName("Inserta, actualiza, obtiene y elimina entradas")
    void crudBasico() {
        TablaHashEncadenada<String, Integer> tabla = new TablaHashEncadenada<>();
        tabla.poner("uno", 1);
        tabla.poner("dos", 2);
        tabla.poner("uno", 10);

        assertEquals(2, tabla.tamanio());
        assertEquals(Optional.of(10), tabla.obtener("uno"));
        assertTrue(tabla.eliminar("dos"));
        assertFalse(tabla.contiene("dos"));
        assertFalse(tabla.eliminar("inexistente"));
    }

    @Test
    @DisplayName("Maneja colisiones forzadas sin perder entradas")
    void colisionesForzadas() {
        record ClaveColision(String id) {
            @Override public int hashCode() { return 42; }
        }
        TablaHashEncadenada<ClaveColision, String> tabla = new TablaHashEncadenada<>();
        tabla.poner(new ClaveColision("A"), "valA");
        tabla.poner(new ClaveColision("B"), "valB");
        tabla.poner(new ClaveColision("C"), "valC");

        assertEquals(Optional.of("valA"), tabla.obtener(new ClaveColision("A")));
        assertEquals(Optional.of("valB"), tabla.obtener(new ClaveColision("B")));
        assertTrue(tabla.eliminar(new ClaveColision("B")));
        assertEquals(Optional.of("valC"), tabla.obtener(new ClaveColision("C")));
    }

    @Test
    @DisplayName("Realiza rehash al superar el factor de carga 0.75")
    void rehashAutomatico() {
        TablaHashEncadenada<Integer, String> tabla = new TablaHashEncadenada<>();
        assertEquals(8, tabla.capacidadActual());
        for (int i = 0; i < 10; i++) {
            tabla.poner(i, "v" + i);
        }
        assertEquals(16, tabla.capacidadActual());
        assertEquals(10, tabla.tamanio());
        for (int i = 0; i < 10; i++) {
            assertEquals(Optional.of("v" + i), tabla.obtener(i));
        }
    }

    @Test
    @DisplayName("Valida claves y valores nulos")
    void validaNulos() {
        TablaHashEncadenada<String, String> tabla = new TablaHashEncadenada<>();
        assertThrows(IllegalArgumentException.class, () -> tabla.poner(null, "a"));
        assertThrows(IllegalArgumentException.class, () -> tabla.poner("a", null));
        assertEquals(Optional.empty(), tabla.obtener(null));
        assertFalse(tabla.eliminar(null));
    }
}
