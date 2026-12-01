package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.util.NoSuchElementException;
import static org.junit.jupiter.api.Assertions.*;

class PilaConMinimoTest {

    @Test
    @DisplayName("Actualiza el mínimo al apilar y desapilar")
    void minimoAlApilarYDesapilar() {
        PilaConMinimo<Integer> pila = new PilaConMinimo<>();
        pila.apilar(5);
        assertEquals(5, pila.minimo());
        pila.apilar(2);
        assertEquals(2, pila.minimo());
        pila.apilar(8);
        assertEquals(2, pila.minimo());
        pila.apilar(1);
        assertEquals(1, pila.minimo());

        assertEquals(1, pila.desapilar());
        assertEquals(2, pila.minimo());
        assertEquals(8, pila.desapilar());
        assertEquals(2, pila.minimo());
        assertEquals(2, pila.desapilar());
        assertEquals(5, pila.minimo());
    }

    @Test
    @DisplayName("Maneja correctamente mínimos duplicados")
    void minimosDuplicados() {
        PilaConMinimo<Integer> pila = new PilaConMinimo<>();
        pila.apilar(3);
        pila.apilar(1);
        pila.apilar(1);
        assertEquals(1, pila.desapilar());
        assertEquals(1, pila.minimo());
        assertEquals(1, pila.desapilar());
        assertEquals(3, pila.minimo());
    }

    @Test
    @DisplayName("Lanza IllegalArgumentException al apilar null")
    void apilarNull() {
        PilaConMinimo<String> pila = new PilaConMinimo<>();
        assertThrows(IllegalArgumentException.class, () -> pila.apilar(null));
    }

    @Test
    @DisplayName("Operaciones sobre pila vacía lanzan NoSuchElementException")
    void pilaVacia() {
        PilaConMinimo<Integer> pila = new PilaConMinimo<>();
        assertTrue(pila.estaVacia());
        assertEquals(0, pila.tamanio());
        assertThrows(NoSuchElementException.class, pila::minimo);
        assertThrows(NoSuchElementException.class, pila::desapilar);
        assertThrows(NoSuchElementException.class, pila::tope);
    }
}
