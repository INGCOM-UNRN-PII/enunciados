package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class EstacionamientoTest {

    private final Estacionamiento est = new Estacionamiento();

    @Test
    @DisplayName("Calcula tarifa sin descuento por menos de 12 horas")
    void tarifaNormal() {
        assertEquals(1500.0, est.calcularEstadia(new Moto("A1"), 3), 0.01);
        assertEquals(5000.0, est.calcularEstadia(new Auto("B2"), 5), 0.01);
        assertEquals(3600.0, est.calcularEstadia(new Camioneta("C3", true), 2), 0.01);
    }

    @Test
    @DisplayName("Aplica 20% de descuento a partir de 12 horas")
    void descuentoEstadiaLarga() {
        assertEquals(9600.0, est.calcularEstadia(new Auto("B2"), 12), 0.01);
    }

    @Test
    @DisplayName("Rechaza horas menores a 1 y patente vacía")
    void rechazaInvalidos() {
        assertThrows(IllegalArgumentException.class, () -> est.calcularEstadia(new Auto("B2"), 0));
        assertThrows(IllegalArgumentException.class, () -> new Moto(""));
    }

    @Test
    @DisplayName("Camioneta simple tiene tarifa menor que doble cabina")
    void camionetaSimpleVsDoble() {
        assertEquals(1500.0, est.calcularEstadia(new Camioneta("C1", false), 1), 0.01);
        assertEquals(1800.0, est.calcularEstadia(new Camioneta("C2", true), 1), 0.01);
    }
}
