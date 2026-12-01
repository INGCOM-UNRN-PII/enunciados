package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.time.LocalTime;
import static org.junit.jupiter.api.Assertions.*;

class EstacionPeajeTest {

    @Test
    @DisplayName("Cobra tarifa base en horario normal y recargo del 25% en hora pico")
    void cobroNormalYHoraPico() {
        EstacionPeaje peaje = new EstacionPeaje();
        CuentaTelepeaje c = new CuentaTelepeaje("AA123BB", CategoriaVehiculo.AUTO, 5000.0);
        peaje.registrarCuenta(c);

        assertEquals(1000.0, peaje.cobrarPase("AA123BB", LocalTime.of(14, 0)));
        assertEquals(1250.0, peaje.cobrarPase("AA123BB", LocalTime.of(8, 30)));
        assertEquals(2750.0, c.saldo());
        assertEquals(2250.0, peaje.totalRecaudado());
    }

    @Test
    @DisplayName("Saldo insuficiente lanza excepción y no altera saldo ni recaudación")
    void saldoInsuficiente() {
        EstacionPeaje peaje = new EstacionPeaje();
        CuentaTelepeaje c = new CuentaTelepeaje("CC999DD", CategoriaVehiculo.CAMION, 1000.0);
        peaje.registrarCuenta(c);
        assertThrows(SaldoInsuficienteException.class, () -> peaje.cobrarPase("CC999DD", LocalTime.of(12, 0)));
        assertEquals(1000.0, c.saldo());
        assertEquals(0.0, peaje.totalRecaudado());
    }

    @Test
    @DisplayName("Recargar aumenta el saldo disponible")
    void recargarSaldo() {
        CuentaTelepeaje c = new CuentaTelepeaje("MOTO1", CategoriaVehiculo.MOTO, 100.0);
        c.recargar(500.0);
        assertEquals(600.0, c.saldo());
    }

    @Test
    @DisplayName("Valida montos negativos y patentes inválidas")
    void validaciones() {
        assertThrows(IllegalArgumentException.class, () -> new CuentaTelepeaje("", CategoriaVehiculo.AUTO, 0));
        CuentaTelepeaje c = new CuentaTelepeaje("AB111CD", CategoriaVehiculo.AUTO, 100);
        assertThrows(IllegalArgumentException.class, () -> c.recargar(0));
    }
}
