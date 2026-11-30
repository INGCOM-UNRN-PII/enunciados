package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class LiquidadorSueldosTest {

    @Test
    @DisplayName("Calcula sueldos individuales según tipo de empleado")
    void sueldosIndividuales() {
        Empleado e1 = new EmpleadoEfectivo("L1", "Ana", 100000, 5);
        Empleado e2 = new EmpleadoPorHora("L2", "Beto", 2000, 40);
        Empleado e3 = new EmpleadoComisionista("L3", "Carla", 50000, 200000, 10);
        assertAll(
            () -> assertEquals(110000.0, e1.calcularSueldo(), 0.01),
            () -> assertEquals(80000.0, e2.calcularSueldo(), 0.01),
            () -> assertEquals(70000.0, e3.calcularSueldo(), 0.01)
        );
    }

    @Test
    @DisplayName("Liquida nómina total polimórficamente")
    void nominaTotal() {
        LiquidadorSueldos liquidador = new LiquidadorSueldos();
        double total = liquidador.totalNomina(List.of(
            new EmpleadoEfectivo("L1", "Ana", 100000, 0),
            new EmpleadoPorHora("L2", "Beto", 1000, 10)
        ));
        assertEquals(110000.0, total, 0.01);
    }

    @Test
    @DisplayName("Nómina vacía devuelve 0")
    void nominaVacia() {
        assertEquals(0.0, new LiquidadorSueldos().totalNomina(List.of()), 0.01);
    }

    @Test
    @DisplayName("Valida precondiciones en superclase y subclases")
    void validaPrecondiciones() {
        assertThrows(IllegalArgumentException.class, () -> new EmpleadoEfectivo("", "Ana", 1000, 1));
        assertThrows(IllegalArgumentException.class, () -> new EmpleadoPorHora("L1", "Ana", -10, 5));
    }
}
