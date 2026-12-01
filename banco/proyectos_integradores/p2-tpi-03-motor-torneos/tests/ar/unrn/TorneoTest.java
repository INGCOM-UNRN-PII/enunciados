package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class TorneoTest {

    @Test
    @DisplayName("Ordena tabla por puntos, diferencia de gol y goles a favor")
    void ordenTabla() {
        Torneo t = new Torneo();
        t.inscribirEquipo("Roca");
        t.inscribirEquipo("Viedma");
        t.inscribirEquipo("Bariloche");
        t.registrarPartido("Roca", "Bariloche", 3, 1);
        t.registrarPartido("Viedma", "Bariloche", 2, 0);
        t.registrarPartido("Roca", "Viedma", 1, 1);

        List<PosicionEquipo> tabla = t.tablaPosiciones();
        assertEquals("Roca", tabla.get(0).nombre());
        assertEquals("Viedma", tabla.get(1).nombre());
        assertEquals("Bariloche", tabla.get(2).nombre());
        assertEquals(4, tabla.get(0).puntos());
        assertEquals(4, tabla.get(0).golesFavor());
    }

    @Test
    @DisplayName("Desempate alfabético cuando todo está igualado")
    void desempateAlfabetico() {
        Torneo t = new Torneo();
        t.inscribirEquipo("Zeta");
        t.inscribirEquipo("Alfa");
        List<PosicionEquipo> tabla = t.tablaPosiciones();
        assertEquals("Alfa", tabla.get(0).nombre());
        assertEquals("Zeta", tabla.get(1).nombre());
    }

    @Test
    @DisplayName("Rechaza equipos duplicados o no inscriptos")
    void validacionesEquipos() {
        Torneo t = new Torneo();
        t.inscribirEquipo("A");
        assertThrows(IllegalArgumentException.class, () -> t.inscribirEquipo("A"));
        assertThrows(IllegalArgumentException.class, () -> t.registrarPartido("A", "B", 1, 0));
    }

    @Test
    @DisplayName("Rechaza goles negativos o partido contra sí mismo")
    void validacionesPartido() {
        Torneo t = new Torneo();
        t.inscribirEquipo("A");
        t.inscribirEquipo("B");
        assertThrows(IllegalArgumentException.class, () -> t.registrarPartido("A", "A", 1, 0));
        assertThrows(IllegalArgumentException.class, () -> t.registrarPartido("A", "B", -1, 0));
    }
}
