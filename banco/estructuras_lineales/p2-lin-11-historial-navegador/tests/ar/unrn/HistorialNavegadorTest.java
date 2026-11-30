package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class HistorialNavegadorTest {

    @Test
    @DisplayName("Navega atrás y adelante manteniendo el historial")
    void atrasYAdelante() {
        HistorialNavegador nav = new HistorialNavegador("unrn.edu.ar");
        nav.visitar("unrn.edu.ar/alumnos");
        nav.visitar("unrn.edu.ar/materias");

        assertEquals("unrn.edu.ar/alumnos", nav.atras());
        assertTrue(nav.puedeIrAdelante());
        assertEquals("unrn.edu.ar", nav.atras());
        assertFalse(nav.puedeIrAtras());
        assertEquals("unrn.edu.ar/alumnos", nav.adelante());
        assertEquals("unrn.edu.ar/alumnos", nav.urlActual());
    }

    @Test
    @DisplayName("Visitar una nueva página limpia el historial hacia adelante")
    void visitarLimpiaAdelante() {
        HistorialNavegador nav = new HistorialNavegador("inicio");
        nav.visitar("p1");
        nav.visitar("p2");
        nav.atras();
        assertTrue(nav.puedeIrAdelante());

        nav.visitar("p3");
        assertFalse(nav.puedeIrAdelante());
        assertEquals("p3", nav.urlActual());
        assertEquals("p1", nav.atras());
    }

    @Test
    @DisplayName("Lanza IllegalStateException cuando no se puede retroceder ni avanzar")
    void limitesDeNavegacion() {
        HistorialNavegador nav = new HistorialNavegador("inicio");
        assertThrows(IllegalStateException.class, nav::atras);
        assertThrows(IllegalStateException.class, nav::adelante);
    }

    @Test
    @DisplayName("Rechaza URLs nulas o en blanco")
    void validaUrls() {
        assertThrows(IllegalArgumentException.class, () -> new HistorialNavegador("  "));
        HistorialNavegador nav = new HistorialNavegador("inicio");
        assertThrows(IllegalArgumentException.class, () -> nav.visitar(null));
    }
}
