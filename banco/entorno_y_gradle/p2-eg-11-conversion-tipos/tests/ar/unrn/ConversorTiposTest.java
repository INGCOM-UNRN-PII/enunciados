package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ConversorTiposTest {
    @Test
    @DisplayName("Convierte long dentro de rango int")
    void conversionEnRango() {
        assertEquals(Integer.MAX_VALUE, ConversorTipos.aEnteroSeguro(Integer.MAX_VALUE));
        assertEquals(Integer.MIN_VALUE, ConversorTipos.aEnteroSeguro(Integer.MIN_VALUE));
    }

    @Test
    @DisplayName("Lanza ArithmeticException ante overflow")
    void overflow() {
        assertThrows(ArithmeticException.class, () -> ConversorTipos.aEnteroSeguro((long) Integer.MAX_VALUE + 1));
        assertThrows(ArithmeticException.class, () -> ConversorTipos.aEnteroSeguro((long) Integer.MIN_VALUE - 1));
    }

    @Test
    @DisplayName("Calcula porcentaje redondeado a 2 decimales")
    void porcentaje() {
        assertEquals(33.33, ConversorTipos.porcentaje(1, 3), 1e-6);
        assertEquals(50.0, ConversorTipos.porcentaje(2, 4), 1e-6);
    }

    @Test
    @DisplayName("Rechaza argumentos inválidos en porcentaje")
    void porcentajeInvalido() {
        assertThrows(IllegalArgumentException.class, () -> ConversorTipos.porcentaje(1, 0));
        assertThrows(IllegalArgumentException.class, () -> ConversorTipos.porcentaje(5, 4));
    }
}
