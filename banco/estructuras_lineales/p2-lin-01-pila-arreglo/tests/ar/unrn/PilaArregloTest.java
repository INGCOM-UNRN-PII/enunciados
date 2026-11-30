package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PilaArregloTest {

    @Test
    @DisplayName("Pila recién creada está vacía y tiene tamaño cero")
    void pilaVaciaAlInicio() {
        PilaArreglo<String> pila = new PilaArreglo<>();
        assertTrue(pila.estaVacia());
        assertEquals(0, pila.tamanio());
        assertEquals(8, pila.capacidadActual());
    }

    @Test
    @DisplayName("Apilar y desapilar respeta orden LIFO")
    void ordenLifo() {
        PilaArreglo<Integer> pila = new PilaArreglo<>();
        pila.apilar(10);
        pila.apilar(20);
        pila.apilar(30);

        assertEquals(30, pila.cima());
        assertEquals(3, pila.tamanio());
        assertEquals(30, pila.desapilar());
        assertEquals(20, pila.desapilar());
        assertEquals(10, pila.desapilar());
        assertTrue(pila.estaVacia());
    }

    @Test
    @DisplayName("Redimensiona duplicando capacidad cuando se llena")
    void redimensionaAlSuperarCapacidad() {
        PilaArreglo<Integer> pila = new PilaArreglo<>(2);
        pila.apilar(1);
        pila.apilar(2);
        assertEquals(2, pila.capacidadActual());

        pila.apilar(3);
        assertEquals(4, pila.capacidadActual());
        assertEquals(3, pila.tamanio());
        assertEquals(3, pila.desapilar());
        assertEquals(2, pila.desapilar());
        assertEquals(1, pila.desapilar());
    }

    @Test
    @DisplayName("Lanza excepciones ante argumentos o estados inválidos")
    void excepcionesEstadoYArgumentos() {
        assertThrows(IllegalArgumentException.class, () -> new PilaArreglo<>(0));
        assertThrows(IllegalArgumentException.class, () -> new PilaArreglo<>(-3));

        PilaArreglo<String> pila = new PilaArreglo<>();
        assertThrows(IllegalArgumentException.class, () -> pila.apilar(null));
        assertThrows(IllegalStateException.class, pila::desapilar);
        assertThrows(IllegalStateException.class, pila::cima);
    }
}
