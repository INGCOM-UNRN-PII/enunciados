package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;

class TablaHashLinealTest {

    @Test
    @DisplayName("Eliminación con tombstone no rompe la búsqueda de claves colisionadas")
    void tombstoneNoRompeSondeo() {
        record ClaveFija(String k) {
            @Override public int hashCode() { return 7; }
        }
        TablaHashLineal<ClaveFija, Integer> tabla = new TablaHashLineal<>();
        tabla.poner(new ClaveFija("A"), 1);
        tabla.poner(new ClaveFija("B"), 2);
        tabla.poner(new ClaveFija("C"), 3);

        assertTrue(tabla.eliminar(new ClaveFija("B")));
        assertEquals(Optional.empty(), tabla.obtener(new ClaveFija("B")));
        assertEquals(Optional.of(3), tabla.obtener(new ClaveFija("C")));

        tabla.poner(new ClaveFija("D"), 4);
        assertEquals(Optional.of(4), tabla.obtener(new ClaveFija("D")));
    }

    @Test
    @DisplayName("Rehashea automáticamente manteniendo el factor de carga bajo control")
    void rehashAutomatico() {
        TablaHashLineal<Integer, String> tabla = new TablaHashLineal<>();
        for (int i = 0; i < 20; i++) {
            tabla.poner(i, "val" + i);
        }
        assertEquals(20, tabla.tamanio());
        assertTrue(tabla.factorDeCarga() <= 0.65);
        for (int i = 0; i < 20; i++) {
            assertEquals(Optional.of("val" + i), tabla.obtener(i));
        }
    }

    @Test
    @DisplayName("Actualiza valor de clave existente sin duplicar tamaño")
    void actualizaExistente() {
        TablaHashLineal<String, String> tabla = new TablaHashLineal<>();
        tabla.poner("host", "localhost");
        tabla.poner("host", "127.0.0.1");
        assertEquals(1, tabla.tamanio());
        assertEquals(Optional.of("127.0.0.1"), tabla.obtener("host"));
    }

    @Test
    @DisplayName("Valida claves y valores nulos")
    void validaNulos() {
        TablaHashLineal<String, String> tabla = new TablaHashLineal<>();
        assertThrows(IllegalArgumentException.class, () -> tabla.poner(null, "x"));
        assertThrows(IllegalArgumentException.class, () -> tabla.poner("x", null));
    }
}
