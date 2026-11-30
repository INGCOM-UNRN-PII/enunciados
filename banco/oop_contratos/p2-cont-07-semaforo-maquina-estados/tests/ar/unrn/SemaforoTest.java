package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SemaforoTest {

    @Test
    @DisplayName("Ciclo completo ROJO -> VERDE -> AMARILLO -> ROJO")
    void cicloCompleto() {
        Semaforo s = new Semaforo();
        assertEquals(EstadoSemaforo.ROJO, s.estadoActual());
        assertFalse(s.puedeCircular());

        s.avanzar();
        assertEquals(EstadoSemaforo.VERDE, s.estadoActual());
        assertTrue(s.puedeCircular());

        s.avanzar();
        assertEquals(EstadoSemaforo.AMARILLO, s.estadoActual());
        assertFalse(s.puedeCircular());

        s.avanzar();
        assertEquals(EstadoSemaforo.ROJO, s.estadoActual());
    }

    @Test
    @DisplayName("Modo intermitente impide avanzar y permite restaurar a ROJO")
    void modoIntermitente() {
        Semaforo s = new Semaforo();
        s.ponerIntermitente();
        assertThrows(IllegalStateException.class, s::avanzar);
        s.restaurar();
        assertEquals(EstadoSemaforo.ROJO, s.estadoActual());
    }

    @Test
    @DisplayName("No permite restaurar si no está en modo intermitente")
    void restaurarInvalido() {
        Semaforo s = new Semaforo();
        assertThrows(IllegalStateException.class, s::restaurar);
    }

    @Test
    @DisplayName("No permite poner intermitente dos veces seguidas")
    void dobleIntermitente() {
        Semaforo s = new Semaforo();
        s.ponerIntermitente();
        assertThrows(IllegalStateException.class, s::ponerIntermitente);
    }
}
