package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class OrdenTopologicoTest {

    @Test
    @DisplayName("Ordena materias respetando todas las correlatividades")
    void ordenCorrelatividades() {
        OrdenTopologico<String> plan = new OrdenTopologico<>();
        plan.agregarDependencia("Prog1", "Prog2");
        plan.agregarDependencia("Mate1", "Prog2");
        plan.agregarDependencia("Prog2", "Estructuras");
        plan.agregarDependencia("Prog2", "POO");

        List<String> orden = plan.ordenar();
        assertEquals(5, orden.size());
        assertTrue(orden.indexOf("Prog1") < orden.indexOf("Prog2"));
        assertTrue(orden.indexOf("Mate1") < orden.indexOf("Prog2"));
        assertTrue(orden.indexOf("Prog2") < orden.indexOf("Estructuras"));
        assertTrue(orden.indexOf("Prog2") < orden.indexOf("POO"));
    }

    @Test
    @DisplayName("Lanza IllegalStateException cuando hay ciclo")
    void detectaCiclo() {
        OrdenTopologico<String> plan = new OrdenTopologico<>();
        plan.agregarDependencia("A", "B");
        plan.agregarDependencia("B", "C");
        plan.agregarDependencia("C", "A");

        assertThrows(IllegalStateException.class, plan::ordenar);
    }

    @Test
    @DisplayName("Incluye vértices independientes y soporta grafo vacío")
    void verticesIndependientesYVacio() {
        OrdenTopologico<Integer> vacio = new OrdenTopologico<>();
        assertTrue(vacio.ordenar().isEmpty());

        vacio.agregarVertice(1);
        vacio.agregarVertice(2);
        assertEquals(2, vacio.ordenar().size());
    }

    @Test
    @DisplayName("Rechaza vértices nulos")
    void rechazaNull() {
        OrdenTopologico<String> plan = new OrdenTopologico<>();
        assertThrows(IllegalArgumentException.class, () -> plan.agregarVertice(null));
        assertThrows(IllegalArgumentException.class, () -> plan.agregarDependencia(null, "B"));
    }
}
