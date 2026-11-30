package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ColaCircularTest {

    @Test
    @DisplayName("Encolar y desencolar respeta orden FIFO")
    void ordenFifo() {
        ColaCircular<String> cola = new ColaCircular<>(3);
        cola.encolar("uno");
        cola.encolar("dos");
        cola.encolar("tres");

        assertTrue(cola.estaLlena());
        assertEquals("uno", cola.frente());
        assertEquals("uno", cola.desencolar());
        assertEquals("dos", cola.desencolar());
        assertEquals("tres", cola.desencolar());
        assertTrue(cola.estaVacia());
    }

    @Test
    @DisplayName("Maneja correctamente la vuelta circular de índices")
    void wrapAroundCircular() {
        ColaCircular<Integer> cola = new ColaCircular<>(3);
        cola.encolar(1);
        cola.encolar(2);
        assertEquals(1, cola.desencolar());
        assertEquals(2, cola.desencolar());

        cola.encolar(3);
        cola.encolar(4);
        cola.encolar(5);
        assertTrue(cola.estaLlena());
        assertEquals(3, cola.desencolar());
        assertEquals(4, cola.desencolar());
        assertEquals(5, cola.desencolar());
    }

    @Test
    @DisplayName("Lanza excepción al encolar en cola llena")
    void errorColaLlena() {
        ColaCircular<Integer> cola = new ColaCircular<>(2);
        cola.encolar(10);
        cola.encolar(20);
        assertThrows(IllegalStateException.class, () -> cola.encolar(30));
    }

    @Test
    @DisplayName("Valida capacidad, nulos y cola vacía")
    void validaciones() {
        assertThrows(IllegalArgumentException.class, () -> new ColaCircular<>(0));
        ColaCircular<String> cola = new ColaCircular<>(2);
        assertThrows(IllegalArgumentException.class, () -> cola.encolar(null));
        assertThrows(IllegalStateException.class, cola::desencolar);
        assertThrows(IllegalStateException.class, cola::frente);
    }
}
