package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class FachadaCineTest {
    @Test
    @DisplayName("iniciarPelicula configura los tres subsistemas correctamente")
    void iniciarPelicula() {
        var p = new Proyector();
        var a = new SistemaAudio();
        var l = new LucesSala();
        var fachada = new FachadaCineEnCasa(p, a, l);

        fachada.iniciarPelicula("HDMI2");
        assertTrue(p.encendido());
        assertEquals("HDMI2", p.entrada());
        assertTrue(a.encendido());
        assertEquals(60, a.volumen());
        assertEquals(15, l.intensidad());
    }

    @Test
    @DisplayName("finalizarPelicula apaga equipos y restaura luces")
    void finalizarPelicula() {
        var p = new Proyector();
        var a = new SistemaAudio();
        var l = new LucesSala();
        var fachada = new FachadaCineEnCasa(p, a, l);

        fachada.iniciarPelicula("HDMI1");
        fachada.finalizarPelicula();
        assertFalse(p.encendido());
        assertFalse(a.encendido());
        assertEquals(100, l.intensidad());
    }

    @Test
    @DisplayName("Rechaza volumen fuera de [0, 100]")
    void volumenInvalido() {
        var a = new SistemaAudio();
        assertThrows(IllegalArgumentException.class, () -> a.fijarVolumen(120));
    }

    @Test
    @DisplayName("Rechaza entrada vacía")
    void entradaVacia() {
        var fachada = new FachadaCineEnCasa(new Proyector(), new SistemaAudio(), new LucesSala());
        assertThrows(IllegalArgumentException.class, () -> fachada.iniciarPelicula(" "));
    }
}
