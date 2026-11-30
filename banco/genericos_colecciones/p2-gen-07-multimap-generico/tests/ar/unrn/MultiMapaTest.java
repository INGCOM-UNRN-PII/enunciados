package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class MultiMapaTest {

    @Test
    @DisplayName("Agrega múltiples valores por clave preservando orden")
    void agregaYObtiene() {
        MultiMapa<String, Integer> mm = new MultiMapa<>();
        mm.agregar("par", 2);
        mm.agregar("par", 4);
        assertIterableEquals(List.of(2, 4), mm.obtener("par"));
        assertTrue(mm.obtener("inexistente").isEmpty());
    }

    @Test
    @DisplayName("Eliminar el último valor remueve la clave del mapa")
    void eliminarRemueveClaveVacia() {
        MultiMapa<String, String> mm = new MultiMapa<>();
        mm.agregar("k", "v1");
        assertTrue(mm.eliminar("k", "v1"));
        assertFalse(mm.claves().contains("k"));
        assertFalse(mm.eliminar("k", "v1"));
    }

    @Test
    @DisplayName("La lista devuelta por obtener es inmutable")
    void listaInmutable() {
        MultiMapa<String, Integer> mm = new MultiMapa<>();
        mm.agregar("a", 1);
        assertThrows(UnsupportedOperationException.class, () -> mm.obtener("a").add(2));
    }

    @Test
    @DisplayName("Rechaza claves o valores nulos")
    void rechazaNulos() {
        MultiMapa<String, Integer> mm = new MultiMapa<>();
        assertThrows(NullPointerException.class, () -> mm.agregar(null, 1));
        assertThrows(NullPointerException.class, () -> mm.agregar("a", null));
    }
}
