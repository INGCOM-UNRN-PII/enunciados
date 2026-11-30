package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class DequeCircularTest {

    @Test
    @DisplayName("Permite insertar y quitar por frente y fondo")
    void operacionesPorAmbosExtremos() {
        DequeCircular<String> deque = new DequeCircular<>();
        deque.agregarFrente("B");
        deque.agregarFrente("A");
        deque.agregarFondo("C");

        assertEquals("A", deque.verFrente());
        assertEquals("C", deque.verFondo());
        assertEquals("A", deque.quitarFrente());
        assertEquals("C", deque.quitarFondo());
        assertEquals("B", deque.quitarFrente());
        assertTrue(deque.estaVacia());
    }

    @Test
    @DisplayName("Redimensiona correctamente preservando orden cuando supera capacidad inicial")
    void redimensionaPreservandoOrden() {
        DequeCircular<Integer> deque = new DequeCircular<>();
        deque.agregarFrente(2);
        deque.agregarFrente(1);
        deque.agregarFondo(3);
        deque.agregarFondo(4);
        deque.agregarFondo(5);
        deque.agregarFrente(0);

        assertEquals(6, deque.tamanio());
        for (int esperado = 0; esperado <= 5; esperado++) {
            assertEquals(esperado, deque.quitarFrente());
        }
    }

    @Test
    @DisplayName("Funciona como pila y como cola")
    void usoComoPilaYCola() {
        DequeCircular<Integer> deque = new DequeCircular<>();
        deque.agregarFondo(10);
        deque.agregarFondo(20);
        assertEquals(20, deque.quitarFondo());
        assertEquals(10, deque.quitarFondo());
    }

    @Test
    @DisplayName("Lanza excepciones ante deque vacío o elemento nulo")
    void excepciones() {
        DequeCircular<String> deque = new DequeCircular<>();
        assertThrows(IllegalArgumentException.class, () -> deque.agregarFrente(null));
        assertThrows(IllegalArgumentException.class, () -> deque.agregarFondo(null));
        assertThrows(IllegalStateException.class, deque::quitarFrente);
        assertThrows(IllegalStateException.class, deque::quitarFondo);
        assertThrows(IllegalStateException.class, deque::verFrente);
        assertThrows(IllegalStateException.class, deque::verFondo);
    }
}
