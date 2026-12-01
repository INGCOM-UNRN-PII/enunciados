package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.util.NoSuchElementException;
import static org.junit.jupiter.api.Assertions.*;

class ColaConDosPilasTest {

    @Test
    @DisplayName("Encola y desencola respetando orden FIFO")
    void ordenFifo() {
        ColaConDosPilas<String> cola = new ColaConDosPilas<>();
        cola.encolar("A");
        cola.encolar("B");
        cola.encolar("C");
        assertEquals(3, cola.tamanio());
        assertEquals("A", cola.frente());
        assertEquals("A", cola.desencolar());
        assertEquals("B", cola.desencolar());
        assertEquals("C", cola.desencolar());
        assertTrue(cola.estaVacia());
    }

    @Test
    @DisplayName("Operaciones intercaladas de encolar y desencolar mantienen orden")
    void operacionesIntercaladas() {
        ColaConDosPilas<Integer> cola = new ColaConDosPilas<>();
        cola.encolar(1);
        cola.encolar(2);
        assertEquals(1, cola.desencolar());
        cola.encolar(3);
        cola.encolar(4);
        assertEquals(2, cola.desencolar());
        assertEquals(3, cola.desencolar());
        assertEquals(4, cola.frente());
        assertEquals(1, cola.tamanio());
    }

    @Test
    @DisplayName("Lanza IllegalArgumentException al encolar null")
    void encolarNullLanzaExcepcion() {
        ColaConDosPilas<Integer> cola = new ColaConDosPilas<>();
        assertThrows(IllegalArgumentException.class, () -> cola.encolar(null));
    }

    @Test
    @DisplayName("Desencolar o consultar frente en cola vacía lanza NoSuchElementException")
    void colaVaciaLanzaExcepcion() {
        ColaConDosPilas<Integer> cola = new ColaConDosPilas<>();
        assertTrue(cola.estaVacia());
        assertThrows(NoSuchElementException.class, cola::desencolar);
        assertThrows(NoSuchElementException.class, cola::frente);
    }
}
