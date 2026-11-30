package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ColaEnlazadaTest {

    @Test
    @DisplayName("Encola y desencola en orden FIFO")
    void ordenFifo() {
        ColaEnlazada<Integer> cola = new ColaEnlazada<>();
        cola.encolar(10);
        cola.encolar(20);
        cola.encolar(30);

        assertEquals(3, cola.tamanio());
        assertEquals(10, cola.frente());
        assertEquals(10, cola.desencolar());
        assertEquals(20, cola.desencolar());
        assertEquals(30, cola.desencolar());
        assertTrue(cola.estaVacia());
    }

    @Test
    @DisplayName("Permite reencolar luego de vaciar completamente la cola")
    void reencolarDespuesDeVaciar() {
        ColaEnlazada<String> cola = new ColaEnlazada<>();
        cola.encolar("A");
        assertEquals("A", cola.desencolar());
        assertTrue(cola.estaVacia());

        cola.encolar("B");
        assertEquals("B", cola.frente());
        assertEquals(1, cola.tamanio());
    }

    @Test
    @DisplayName("Limpiar restablece la cola a estado vacío")
    void limpiarCola() {
        ColaEnlazada<String> cola = new ColaEnlazada<>();
        cola.encolar("X");
        cola.encolar("Y");
        cola.limpiar();
        assertTrue(cola.estaVacia());
        assertEquals(0, cola.tamanio());
        assertThrows(IllegalStateException.class, cola::desencolar);
    }

    @Test
    @DisplayName("Lanza excepciones ante null o cola vacía")
    void excepciones() {
        ColaEnlazada<String> cola = new ColaEnlazada<>();
        assertThrows(IllegalArgumentException.class, () -> cola.encolar(null));
        assertThrows(IllegalStateException.class, cola::frente);
        assertThrows(IllegalStateException.class, cola::desencolar);
    }
}
