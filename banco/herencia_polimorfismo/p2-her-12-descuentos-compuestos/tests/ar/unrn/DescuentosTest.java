package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class DescuentosTest {

    @Test
    @DisplayName("DescuentoCompuesto aplica reglas en orden secuencial")
    void descuentoCompuesto() {
        ReglaDescuento compuesta = new DescuentoCompuesto(List.of(
            new DescuentoPorcentaje(20),
            new DescuentoMontoFijo(100)
        ));
        // 1000 -> 800 -> 700
        assertEquals(700.0, compuesta.aplicar(1000.0), 0.01);
    }

    @Test
    @DisplayName("DescuentoMontoFijo nunca devuelve precio negativo")
    void montoFijoPisoCero() {
        ReglaDescuento d = new DescuentoMontoFijo(500.0);
        assertEquals(0.0, d.aplicar(300.0), 0.01);
    }

    @Test
    @DisplayName("DescuentoCompuesto vacío deja el precio intacto")
    void compuestoVacio() {
        assertEquals(500.0, new DescuentoCompuesto(List.of()).aplicar(500.0), 0.01);
    }

    @Test
    @DisplayName("Rechaza porcentajes y montos inválidos")
    void rechazaInvalidos() {
        assertThrows(IllegalArgumentException.class, () -> new DescuentoPorcentaje(101));
        assertThrows(IllegalArgumentException.class, () -> new DescuentoMontoFijo(-1));
    }
}
