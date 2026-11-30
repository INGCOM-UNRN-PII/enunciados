package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PilaFijaTest {
    @Test
    @DisplayName("Apila, consulta cima y desapila en orden LIFO")
    void lifo() {
        PilaFija pila = new PilaFija(3);
        pila.apilar(10);
        pila.apilar(20);
        assertEquals(20, pila.cima());
        assertEquals(2, pila.tamano());
        assertEquals(20, pila.desapilar());
        assertEquals(10, pila.desapilar());
    }

    @Test
    @DisplayName("Lanza DesbordamientoPilaException al exceder capacidad")
    void desbordamiento() {
        PilaFija pila = new PilaFija(1);
        pila.apilar(1);
        assertThrows(DesbordamientoPilaException.class, () -> pila.apilar(2));
    }

    @Test
    @DisplayName("Lanza PilaVaciaException en cima y desapilar cuando está vacía")
    void pilaVacia() {
        PilaFija pila = new PilaFija(2);
        assertThrows(PilaVaciaException.class, pila::cima);
        assertThrows(PilaVaciaException.class, pila::desapilar);
    }

    @Test
    @DisplayName("Rechaza capacidad no positiva")
    void capacidadInvalida() {
        assertThrows(IllegalArgumentException.class, () -> new PilaFija(0));
    }
}
