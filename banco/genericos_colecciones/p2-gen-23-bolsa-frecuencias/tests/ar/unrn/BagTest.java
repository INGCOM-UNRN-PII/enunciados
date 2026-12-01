package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import static org.junit.jupiter.api.Assertions.*;

class BagTest {
    @Test
    @DisplayName("Agrega con multiplicidad y encuentra el más frecuente")
    void agregarYMasFrecuente() {
        Bag<String> bag = new Bag<>();
        bag.agregar("manzana");
        bag.agregar("pera", 3);
        bag.agregar("manzana");

        assertEquals(2, bag.contar("manzana"));
        assertEquals(3, bag.contar("pera"));
        assertEquals(5, bag.totalElementos());
        assertEquals("pera", bag.masFrecuente().orElseThrow());
        assertEquals(Set.of("manzana", "pera"), bag.elementosUnicos());
    }

    @Test
    @DisplayName("Quitar decrementa y remueve al llegar a cero")
    void quitar() {
        Bag<String> bag = new Bag<>();
        bag.agregar("a", 2);
        assertTrue(bag.quitar("a"));
        assertEquals(1, bag.contar("a"));
        assertTrue(bag.quitar("a"));
        assertEquals(0, bag.contar("a"));
        assertFalse(bag.quitar("a"));
        assertTrue(bag.masFrecuente().isEmpty());
    }

    @Test
    @DisplayName("Iterador repite cada elemento según su frecuencia")
    void iterador() {
        Bag<String> bag = new Bag<>();
        bag.agregar("x", 2);
        bag.agregar("y", 1);
        List<String> lista = new ArrayList<>();
        bag.forEach(lista::add);
        assertEquals(List.of("x", "x", "y"), lista);
    }

    @Test
    @DisplayName("Valida argumentos nulos y cantidades no positivas")
    void validaciones() {
        Bag<String> bag = new Bag<>();
        assertThrows(IllegalArgumentException.class, () -> bag.agregar(null));
        assertThrows(IllegalArgumentException.class, () -> bag.agregar("a", 0));
    }
}
