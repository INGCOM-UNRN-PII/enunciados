package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.time.LocalTime;

import static org.junit.jupiter.api.Assertions.*;

class CalculadoraPrecioHorarioTest {

    @ParameterizedTest(name = "Hora {0}:{1} -> factor esperado {2}")
    @CsvSource({
            "5, 59, 110.0",
            "6, 0, 100.0",
            "17, 59, 100.0",
            "18, 0, 75.0",
            "19, 59, 75.0",
            "20, 0, 100.0",
            "21, 59, 100.0",
            "22, 0, 110.0",
            "0, 0, 110.0"
    })
    @DisplayName("Aplica tarifa correcta según franja horaria y bordes")
    void franjasHorarias(int hora, int minuto, double esperado) {
        CalculadoraPrecioHorario calc = new CalculadoraPrecioHorario(() -> LocalTime.of(hora, minuto));
        assertEquals(esperado, calc.calcular(100.0), 1e-6);
    }

    @Test
    @DisplayName("Rechaza reloj nulo")
    void relojNulo() {
        assertThrows(IllegalArgumentException.class, () -> new CalculadoraPrecioHorario(null));
    }

    @Test
    @DisplayName("Rechaza precio base no positivo")
    void precioInvalido() {
        CalculadoraPrecioHorario calc = new CalculadoraPrecioHorario(() -> LocalTime.NOON);
        assertThrows(IllegalArgumentException.class, () -> calc.calcular(0));
        assertThrows(IllegalArgumentException.class, () -> calc.calcular(-10));
    }
}
