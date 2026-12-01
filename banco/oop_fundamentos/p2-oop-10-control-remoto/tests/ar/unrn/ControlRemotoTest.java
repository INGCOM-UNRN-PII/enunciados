package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ControlRemotoTest {
    @Test
    @DisplayName("Apagado rechaza comandos y volumen efectivo es cero")
    void apagado() {
        ControlRemoto cr = new ControlRemoto();
        assertFalse(cr.estaEncendido());
        assertEquals(0, cr.volumenEfectivo());
        assertThrows(IllegalStateException.class, cr::subirCanal);
        assertThrows(IllegalStateException.class, cr::subirVolumen);
    }

    @Test
    @DisplayName("Navegación de canales con wrap-around")
    void canalesWrapAround() {
        ControlRemoto cr = new ControlRemoto();
        cr.toggleEncendido();
        cr.bajarCanal();
        assertEquals(999, cr.canalActual());
        cr.subirCanal();
        assertEquals(1, cr.canalActual());
        cr.irACanal(42);
        assertEquals(42, cr.canalActual());
    }

    @Test
    @DisplayName("Mute anula volumen efectivo y subir volumen lo desactiva")
    void muteYVolumen() {
        ControlRemoto cr = new ControlRemoto();
        cr.toggleEncendido();
        cr.toggleMute();
        assertTrue(cr.estaMuteado());
        assertEquals(0, cr.volumenEfectivo());
        cr.subirVolumen();
        assertFalse(cr.estaMuteado());
        assertEquals(21, cr.volumenEfectivo());
    }

    @Test
    @DisplayName("Rechaza canal inválido")
    void canalInvalido() {
        ControlRemoto cr = new ControlRemoto();
        cr.toggleEncendido();
        assertThrows(IllegalArgumentException.class, () -> cr.irACanal(0));
        assertThrows(IllegalArgumentException.class, () -> cr.irACanal(1000));
    }
}
