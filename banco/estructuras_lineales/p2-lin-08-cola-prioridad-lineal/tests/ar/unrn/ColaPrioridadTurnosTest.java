package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ColaPrioridadTurnosTest {

    @Test
    @DisplayName("Atiende primero los turnos de mayor urgencia (menor número)")
    void atiendePorPrioridad() {
        ColaPrioridadTurnos cola = new ColaPrioridadTurnos();
        cola.encolar(new Turno("Ana", 3));
        cola.encolar(new Turno("Luis", 1));
        cola.encolar(new Turno("Sofía", 2));

        assertEquals("Luis", cola.verSiguiente().paciente());
        assertEquals("Luis", cola.atenderSiguiente().paciente());
        assertEquals("Sofía", cola.atenderSiguiente().paciente());
        assertEquals("Ana", cola.atenderSiguiente().paciente());
        assertTrue(cola.estaVacia());
    }

    @Test
    @DisplayName("Respeta orden FIFO entre turnos con igual prioridad")
    void empateFifo() {
        ColaPrioridadTurnos cola = new ColaPrioridadTurnos();
        cola.encolar(new Turno("Primero", 2));
        cola.encolar(new Turno("Urgente", 1));
        cola.encolar(new Turno("Segundo", 2));
        cola.encolar(new Turno("Tercero", 2));

        assertEquals("Urgente", cola.atenderSiguiente().paciente());
        assertEquals("Primero", cola.atenderSiguiente().paciente());
        assertEquals("Segundo", cola.atenderSiguiente().paciente());
        assertEquals("Tercero", cola.atenderSiguiente().paciente());
    }

    @Test
    @DisplayName("Valida datos de Turno")
    void validaTurno() {
        assertThrows(IllegalArgumentException.class, () -> new Turno("", 1));
        assertThrows(IllegalArgumentException.class, () -> new Turno(null, 1));
        assertThrows(IllegalArgumentException.class, () -> new Turno("Juan", 0));
    }

    @Test
    @DisplayName("Lanza excepciones ante cola vacía o turno nulo")
    void excepcionesCola() {
        ColaPrioridadTurnos cola = new ColaPrioridadTurnos();
        assertThrows(IllegalArgumentException.class, () -> cola.encolar(null));
        assertThrows(IllegalStateException.class, cola::atenderSiguiente);
        assertThrows(IllegalStateException.class, cola::verSiguiente);
    }
}
