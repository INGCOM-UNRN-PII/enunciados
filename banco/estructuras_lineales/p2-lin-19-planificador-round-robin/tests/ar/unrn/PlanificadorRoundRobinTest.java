package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class PlanificadorRoundRobinTest {

    @Test
    @DisplayName("Planifica múltiples procesos respetando quantum y reencolado")
    void planificacionMultiplesProcesos() {
        PlanificadorRoundRobin plan = new PlanificadorRoundRobin(3);
        plan.agregarProceso(new Proceso("P1", 5));
        plan.agregarProceso(new Proceso("P2", 2));
        plan.agregarProceso(new Proceso("P3", 6));
        assertEquals(3, plan.pendientes());
        List<String> traza = plan.ejecutarTodo();
        assertEquals(List.of("P1", "P2", "P3", "P1", "P3"), traza);
        assertEquals(0, plan.pendientes());
    }

    @Test
    @DisplayName("Cola vacía devuelve traza vacía")
    void colaVacia() {
        PlanificadorRoundRobin plan = new PlanificadorRoundRobin(2);
        assertEquals(List.of(), plan.ejecutarTodo());
    }

    @Test
    @DisplayName("Valida quantum, proceso no nulo y parámetros de Proceso")
    void validaciones() {
        assertThrows(IllegalArgumentException.class, () -> new PlanificadorRoundRobin(0));
        assertThrows(IllegalArgumentException.class, () -> new Proceso("", 5));
        assertThrows(IllegalArgumentException.class, () -> new Proceso("P1", 0));
        PlanificadorRoundRobin plan = new PlanificadorRoundRobin(2);
        assertThrows(IllegalArgumentException.class, () -> plan.agregarProceso(null));
    }

    @Test
    @DisplayName("Proceso con tiempo menor o igual al quantum termina en un turno")
    void procesoCorto() {
        PlanificadorRoundRobin plan = new PlanificadorRoundRobin(4);
        plan.agregarProceso(new Proceso("A", 4));
        plan.agregarProceso(new Proceso("B", 1));
        assertEquals(List.of("A", "B"), plan.ejecutarTodo());
    }
}
