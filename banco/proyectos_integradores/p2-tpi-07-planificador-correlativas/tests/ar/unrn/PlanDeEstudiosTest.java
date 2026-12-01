package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.util.List;
import java.util.Set;
import static org.junit.jupiter.api.Assertions.*;

class PlanDeEstudiosTest {

    @Test
    @DisplayName("Calcula materias habilitadas según aprobadas")
    void materiasHabilitadas() {
        PlanDeEstudios plan = new PlanDeEstudios();
        plan.agregarMateria("P1");
        plan.agregarMateria("P2");
        plan.agregarMateria("ED");
        plan.agregarCorrelativa("P2", "P1");
        plan.agregarCorrelativa("ED", "P2");

        assertEquals(List.of("P1"), plan.materiasHabilitadas(Set.of()));
        assertEquals(List.of("P2"), plan.materiasHabilitadas(Set.of("P1")));
        assertEquals(List.of("ED"), plan.materiasHabilitadas(Set.of("P1", "P2")));
    }

    @Test
    @DisplayName("Genera orden topológico determinístico desempatando alfabéticamente")
    void ordenSugerido() {
        PlanDeEstudios plan = new PlanDeEstudios();
        plan.agregarMateria("Algoritmos");
        plan.agregarMateria("Bases");
        plan.agregarMateria("Proyecto");
        plan.agregarCorrelativa("Proyecto", "Algoritmos");
        plan.agregarCorrelativa("Proyecto", "Bases");

        assertEquals(List.of("Algoritmos", "Bases", "Proyecto"), plan.ordenSugerido());
    }

    @Test
    @DisplayName("Detecta ciclo de correlativas y lanza IllegalStateException")
    void detectaCiclo() {
        PlanDeEstudios plan = new PlanDeEstudios();
        plan.agregarMateria("A");
        plan.agregarMateria("B");
        plan.agregarCorrelativa("A", "B");
        plan.agregarCorrelativa("B", "A");
        assertThrows(IllegalStateException.class, plan::ordenSugerido);
    }

    @Test
    @DisplayName("Valida materias inexistentes y autocorrelatividad")
    void validaciones() {
        PlanDeEstudios plan = new PlanDeEstudios();
        plan.agregarMateria("P1");
        assertThrows(IllegalArgumentException.class, () -> plan.agregarCorrelativa("P1", "P1"));
        assertThrows(IllegalArgumentException.class, () -> plan.agregarCorrelativa("P1", "X"));
    }
}
