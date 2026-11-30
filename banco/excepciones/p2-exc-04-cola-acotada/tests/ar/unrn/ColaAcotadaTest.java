package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ColaAcotadaTest {
    @Test
    @DisplayName("Respeta orden FIFO y capacidad")
    void fifo() {
        ColaAcotada<String> cola = new ColaAcotada<>(2);
        cola.encolar("uno");
        cola.encolar("dos");
        assertEquals(2, cola.cantidad());
        assertEquals("uno", cola.desencolar());
        assertEquals("dos", cola.desencolar());
        assertEquals(0, cola.cantidad());
    }

    @Test
    @DisplayName("Lanza ColaLlenaException al exceder capacidad")
    void colaLlena() {
        ColaAcotada<Integer> cola = new ColaAcotada<>(1);
        cola.encolar(10);
        assertThrows(ColaLlenaException.class, () -> cola.encolar(20));
    }

    @Test
    @DisplayName("Lanza ColaVaciaException al desencolar vacía")
    void colaVacia() {
        ColaAcotada<Integer> cola = new ColaAcotada<>(2);
        assertThrows(ColaVaciaException.class, cola::desencolar);
    }

    @Test
    @DisplayName("Rechaza capacidad inválida o elemento nulo")
    void argumentosInvalidos() {
        assertThrows(IllegalArgumentException.class, () -> new ColaAcotada<>(0));
        ColaAcotada<String> cola = new ColaAcotada<>(2);
        assertThrows(IllegalArgumentException.class, () -> cola.encolar(null));
    }
}
