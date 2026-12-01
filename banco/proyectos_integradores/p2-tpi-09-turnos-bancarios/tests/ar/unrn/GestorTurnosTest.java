package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;

class GestorTurnosTest {

    @Test
    @DisplayName("Atiende primero mayor prioridad y respeta FIFO ante empate")
    void ordenPrioridadYFifo() {
        GestorTurnos g = new GestorTurnos();
        g.emitirTurno(PrioridadTurno.GENERAL);
        g.emitirTurno(PrioridadTurno.VIP);
        g.emitirTurno(PrioridadTurno.PRIORITARIO);
        g.emitirTurno(PrioridadTurno.VIP);

        assertEquals("T-2", g.atenderSiguiente().orElseThrow().codigo());
        assertEquals("T-4", g.atenderSiguiente().orElseThrow().codigo());
        assertEquals("T-3", g.atenderSiguiente().orElseThrow().codigo());
        assertEquals("T-1", g.atenderSiguiente().orElseThrow().codigo());
        assertEquals(4, g.atendidosTotal());
        assertEquals(0, g.enEspera());
    }

    @Test
    @DisplayName("Atender cuando no hay turnos devuelve Optional.empty()")
    void sinTurnos() {
        GestorTurnos g = new GestorTurnos();
        assertEquals(Optional.empty(), g.atenderSiguiente());
    }

    @Test
    @DisplayName("Contabiliza correctamente turnos en espera")
    void enEspera() {
        GestorTurnos g = new GestorTurnos();
        g.emitirTurno(PrioridadTurno.GENERAL);
        g.emitirTurno(PrioridadTurno.VIP);
        assertEquals(2, g.enEspera());
        g.atenderSiguiente();
        assertEquals(1, g.enEspera());
    }

    @Test
    @DisplayName("Lanza IllegalArgumentException si prioridad es nula")
    void prioridadNula() {
        GestorTurnos g = new GestorTurnos();
        assertThrows(IllegalArgumentException.class, () -> g.emitirTurno(null));
    }
}
