package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PilaEnlazadaTest {

    @Test
    @DisplayName("Apilar, consultar cima y desapilar en orden LIFO")
    void operacionesBasicasLifo() {
        PilaEnlazada<String> pila = new PilaEnlazada<>();
        pila.apilar("A");
        pila.apilar("B");
        pila.apilar("C");

        assertEquals(3, pila.tamanio());
        assertEquals("C", pila.cima());
        assertEquals("C", pila.desapilar());
        assertEquals("B", pila.desapilar());
        assertEquals("A", pila.desapilar());
        assertTrue(pila.estaVacia());
    }

    @Test
    @DisplayName("Limpiar vacía la pila correctamente y permite reutilizarla")
    void limpiarPila() {
        PilaEnlazada<Integer> pila = new PilaEnlazada<>();
        pila.apilar(1);
        pila.apilar(2);
        pila.limpiar();

        assertTrue(pila.estaVacia());
        assertEquals(0, pila.tamanio());
        pila.apilar(99);
        assertEquals(99, pila.cima());
    }

    @Test
    @DisplayName("Rechaza elementos nulos")
    void rechazaNull() {
        PilaEnlazada<String> pila = new PilaEnlazada<>();
        assertThrows(IllegalArgumentException.class, () -> pila.apilar(null));
    }

    @Test
    @DisplayName("Desapilar o consultar cima en pila vacía lanza IllegalStateException")
    void errorEnPilaVacia() {
        PilaEnlazada<Double> pila = new PilaEnlazada<>();
        assertThrows(IllegalStateException.class, pila::desapilar);
        assertThrows(IllegalStateException.class, pila::cima);
    }
}
