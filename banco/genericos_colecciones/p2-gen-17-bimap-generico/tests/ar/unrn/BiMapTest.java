package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class BiMapTest {
    @Test
    @DisplayName("Consulta bidireccional y tamaño consistente")
    void consultaBidireccional() {
        BiMap<String, Integer> map = new BiMap<>();
        map.put("uno", 1);
        map.put("dos", 2);
        assertEquals(1, map.getByKey("uno"));
        assertEquals("dos", map.getByValue(2));
        assertEquals(2, map.size());
    }

    @Test
    @DisplayName("Impide asociar el mismo valor a otra clave")
    void rechazaValorDuplicado() {
        BiMap<String, Integer> map = new BiMap<>();
        map.put("uno", 1);
        assertThrows(IllegalArgumentException.class, () -> map.put("otra", 1));
    }

    @Test
    @DisplayName("Reemplazar clave limpia el valor anterior")
    void reemplazarClave() {
        BiMap<String, Integer> map = new BiMap<>();
        map.put("uno", 1);
        map.put("uno", 10);
        assertFalse(map.containsValue(1));
        assertEquals(10, map.getByKey("uno"));
        assertEquals("uno", map.getByValue(10));
        assertEquals(1, map.size());
    }

    @Test
    @DisplayName("Eliminar e invertir mantienen consistencia")
    void eliminarEInvertir() {
        BiMap<String, Integer> map = new BiMap<>();
        map.put("a", 100);
        map.put("b", 200);
        BiMap<Integer, String> inv = map.inverse();
        assertEquals("a", inv.getByKey(100));
        assertEquals(200, map.removeByKey("b"));
        assertNull(map.getByValue(200));
        assertEquals(1, map.size());
    }
}
