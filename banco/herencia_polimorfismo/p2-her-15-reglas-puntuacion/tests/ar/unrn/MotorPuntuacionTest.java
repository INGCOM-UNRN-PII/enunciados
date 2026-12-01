package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class MotorPuntuacionTest {
    @Test
    @DisplayName("Evalúa todas las reglas combinadas para jefe con racha")
    void evaluarJefeConRacha() {
        MotorPuntuacion motor = new MotorPuntuacion(List.of(
                new ReglaBase(),
                new ReglaBonusRacha(50),
                new ReglaBonusJefe(3)
        ));
        EventoJuego evento = new EventoJuego(100, 4, true);
        // 100 + 200 + 200 = 500
        assertEquals(500, motor.evaluar(evento));
    }

    @Test
    @DisplayName("Sin jefe no aplica bonus de jefe")
    void evaluarEnemigoComun() {
        MotorPuntuacion motor = new MotorPuntuacion(List.of(
                new ReglaBase(),
                new ReglaBonusJefe(3)
        ));
        assertEquals(100, motor.evaluar(new EventoJuego(100, 2, false)));
    }

    @Test
    @DisplayName("Motor vacío retorna cero")
    void motorVacio() {
        MotorPuntuacion motor = new MotorPuntuacion(List.of());
        assertEquals(0, motor.evaluar(new EventoJuego(100, 5, true)));
    }

    @Test
    @DisplayName("Valida parámetros inválidos")
    void validaciones() {
        assertThrows(IllegalArgumentException.class, () -> new EventoJuego(-1, 0, false));
        assertThrows(IllegalArgumentException.class, () -> new ReglaBonusRacha(-5));
        assertThrows(IllegalArgumentException.class, () -> new ReglaBonusJefe(0));
        assertThrows(IllegalArgumentException.class, () -> new MotorPuntuacion(null));
    }
}
