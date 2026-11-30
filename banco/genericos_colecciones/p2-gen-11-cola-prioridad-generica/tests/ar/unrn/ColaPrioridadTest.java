package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Comparator;
import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.*;

class ColaPrioridadTest {

    record Tarea(String nombre, int prioridad) {}

    @Test
    @DisplayName("Desencola según el comparador de prioridad")
    void ordenPorPrioridad() {
        ColaPrioridad<Tarea> cola = new ColaPrioridad<>(Comparator.comparingInt(Tarea::prioridad));
        cola.encolar(new Tarea("Baja", 10));
        cola.encolar(new Tarea("Urgente", 1));
        cola.encolar(new Tarea("Media", 5));

        assertEquals("Urgente", cola.siguiente().nombre());
        assertEquals("Urgente", cola.desencolar().nombre());
        assertEquals("Media", cola.desencolar().nombre());
        assertEquals("Baja", cola.desencolar().nombre());
        assertTrue(cola.estaVacia());
    }

    @Test
    @DisplayName("Lanza NoSuchElementException cuando está vacía")
    void colaVacia() {
        ColaPrioridad<Integer> cola = new ColaPrioridad<>(Integer::compareTo);
        assertThrows(NoSuchElementException.class, cola::siguiente);
        assertThrows(NoSuchElementException.class, cola::desencolar);
    }

    @Test
    @DisplayName("Rechaza comparador nulo y elemento nulo")
    void rechazaNulos() {
        assertThrows(NullPointerException.class, () -> new ColaPrioridad<String>(null));
        ColaPrioridad<String> cola = new ColaPrioridad<>(String::compareTo);
        assertThrows(IllegalArgumentException.class, () -> cola.encolar(null));
    }

    @Test
    @DisplayName("tamanio refleja la cantidad actual de elementos")
    void tamanio() {
        ColaPrioridad<Integer> cola = new ColaPrioridad<>(Integer::compareTo);
        cola.encolar(3);
        cola.encolar(1);
        assertEquals(2, cola.tamanio());
    }
}
