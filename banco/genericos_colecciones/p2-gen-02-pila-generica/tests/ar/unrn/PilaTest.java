package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PilaTest {

    @Test
    @DisplayName("Respeta orden LIFO al apilar y desapilar")
    void ordenLifo() {
        Pila<String> p = new Pila<>();
        p.apilar("primero");
        p.apilar("segundo");
        assertEquals(2, p.tamanio());
        assertEquals("segundo", p.cima());
        assertEquals("segundo", p.desapilar());
        assertEquals("primero", p.desapilar());
        assertTrue(p.estaVacia());
    }

    @Test
    @DisplayName("Lanza PilaVaciaException al consultar cima o desapilar vacía")
    void pilaVacia() {
        Pila<Integer> p = new Pila<>();
        assertThrows(PilaVaciaException.class, p::cima);
        assertThrows(PilaVaciaException.class, p::desapilar);
    }

    @Test
    @DisplayName("Rechaza apilar null")
    void rechazaNull() {
        Pila<String> p = new Pila<>();
        assertThrows(IllegalArgumentException.class, () -> p.apilar(null));
    }

    @Test
    @DisplayName("cima no remueve el elemento")
    void cimaNoRemueve() {
        Pila<Integer> p = new Pila<>();
        p.apilar(99);
        assertEquals(99, p.cima());
        assertEquals(1, p.tamanio());
    }
}
