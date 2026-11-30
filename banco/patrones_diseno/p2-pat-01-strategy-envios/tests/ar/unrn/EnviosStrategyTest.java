package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class EnviosStrategyTest {
    @Test
    @DisplayName("Calcula envío estándar y cambia dinámicamente a exprés")
    void cambioDinamico() {
        Paquete p = new Paquete(2.0, 10.0, 500.0);
        CalculadoraEnvio calc = new CalculadoraEnvio(new EnvioEstandar());
        assertEquals(160.0, calc.calcular(p), 0.001);
        calc.cambiarEstrategia(new EnvioExpres());
        assertEquals(365.0, calc.calcular(p), 0.001);
    }

    @Test
    @DisplayName("Envío gratis aplica cuando supera el monto mínimo")
    void envioGratis() {
        CalculadoraEnvio calc = new CalculadoraEnvio(new EnvioGratisPorMonto(1000.0, new EnvioEstandar()));
        assertEquals(0.0, calc.calcular(new Paquete(5, 20, 1000)), 0.001);
        assertEquals(240.0, calc.calcular(new Paquete(5, 20, 999)), 0.001);
    }

    @Test
    @DisplayName("Valida datos de paquete")
    void validaPaquete() {
        assertThrows(IllegalArgumentException.class, () -> new Paquete(0, 10, 100));
        assertThrows(IllegalArgumentException.class, () -> new Paquete(1, -5, 100));
    }

    @Test
    @DisplayName("No permite estrategia nula")
    void estrategiaNoNula() {
        assertThrows(NullPointerException.class, () -> new CalculadoraEnvio(null));
    }
}
