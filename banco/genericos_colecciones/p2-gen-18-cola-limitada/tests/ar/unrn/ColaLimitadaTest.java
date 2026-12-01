package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class ColaLimitadaTest {
    @Test
    @DisplayName("Comportamiento FIFO y control de capacidad")
    void fifoYCapacidad() {
        ColaLimitada<String> cola = new ColaLimitada<>(2);
        assertTrue(cola.offer("A"));
        assertTrue(cola.offer("B"));
        assertTrue(cola.isFull());
        assertFalse(cola.offer("C"));
        assertThrows(IllegalStateException.class, () -> cola.add("C"));
        assertEquals("A", cola.peek());
        assertEquals("A", cola.poll());
        assertEquals("B", cola.poll());
        assertNull(cola.poll());
    }

    @Test
    @DisplayName("Iteración mantiene orden FIFO")
    void iteracion() {
        ColaLimitada<Integer> cola = new ColaLimitada<>(3);
        cola.add(10);
        cola.add(20);
        cola.add(30);
        List<Integer> vista = new ArrayList<>();
        cola.forEach(vista::add);
        assertEquals(List.of(10, 20, 30), vista);
        assertEquals(3, cola.size());
    }

    @Test
    @DisplayName("Rechaza elementos nulos y capacidad inválida")
    void validaciones() {
        assertThrows(IllegalArgumentException.class, () -> new ColaLimitada<>(0));
        ColaLimitada<String> cola = new ColaLimitada<>(2);
        assertThrows(IllegalArgumentException.class, () -> cola.offer(null));
        assertThrows(IllegalArgumentException.class, () -> cola.add(null));
    }

    @Test
    @DisplayName("Cola vacía reporta estado correcto")
    void vacia() {
        ColaLimitada<Integer> cola = new ColaLimitada<>(5);
        assertTrue(cola.isEmpty());
        assertFalse(cola.isFull());
        assertEquals(5, cola.capacidad());
        assertNull(cola.peek());
    }
}
