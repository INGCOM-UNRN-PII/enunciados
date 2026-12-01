package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

class CalculadorFacturaTest {

    private final CalculadorFactura calc = new CalculadorFactura();

    @ParameterizedTest(name = "{0} + {1} sobre {2} = {3}")
    @CsvSource({
            "ALIMENTOS, DEBITO, 1000.0, 1105.0",
            "ELECTRONICA, EFECTIVO, 1000.0, 1149.5",
            "LIBROS, CREDITO, 1000.0, 1100.0",
            "LIBROS, EFECTIVO, 200.0, 190.0"
    })
    @DisplayName("Calcula combinaciones de categoría y medio de pago")
    void combinaciones(CategoriaProducto cat, MedioPago medio, double neto, double esperado) {
        assertEquals(esperado, calc.calcularTotal(neto, cat, medio), 1e-6);
    }

    @Test
    @DisplayName("Rechaza neto no positivo o enums nulos")
    void entradasInvalidas() {
        assertThrows(IllegalArgumentException.class,
                () -> calc.calcularTotal(0, CategoriaProducto.LIBROS, MedioPago.DEBITO));
        assertThrows(IllegalArgumentException.class,
                () -> calc.calcularTotal(100, null, MedioPago.DEBITO));
        assertThrows(IllegalArgumentException.class,
                () -> calc.calcularTotal(100, CategoriaProducto.LIBROS, null));
    }
}
