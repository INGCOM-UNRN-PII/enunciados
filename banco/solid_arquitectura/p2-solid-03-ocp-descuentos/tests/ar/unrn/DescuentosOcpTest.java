package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class DescuentosOcpTest {
    @Test
    @DisplayName("Aplica múltiples reglas combinadas")
    void combinaReglas() {
        Compra c = new Compra(1000.0, 5);
        CalculadorPrecio calc = new CalculadorPrecio();
        double finalPrice = calc.precioFinal(c, List.of(
                new DescuentoPorcentaje(10),
                new DescuentoMontoFijo(50),
                new DescuentoPorCantidad(5, 5)
        ));
        assertEquals(800.0, finalPrice, 0.001);
    }

    @Test
    @DisplayName("El precio final nunca es negativo")
    void pisoEnCero() {
        Compra c = new Compra(100.0, 1);
        CalculadorPrecio calc = new CalculadorPrecio();
        assertEquals(0.0, calc.precioFinal(c, List.of(new DescuentoMontoFijo(500.0))), 0.001);
    }

    @Test
    @DisplayName("Extensible con nueva regla sin tocar CalculadorPrecio")
    void extensibleOcp() {
        Compra c = new Compra(200.0, 2);
        ReglaDescuento cuponFijo = compra -> 25.0;
        assertEquals(175.0, new CalculadorPrecio().precioFinal(c, List.of(cuponFijo)), 0.001);
    }

    @Test
    @DisplayName("Valida porcentajes y datos de compra")
    void validaciones() {
        assertThrows(IllegalArgumentException.class, () -> new Compra(-10, 1));
        assertThrows(IllegalArgumentException.class, () -> new DescuentoPorcentaje(120));
        assertThrows(IllegalArgumentException.class, () -> new DescuentoMontoFijo(-1));
    }
}
