package ar.unrn;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class BilleteraVirtualTest {

    private LocalDate hoy;
    private BilleteraVirtual billetera;

    @BeforeEach
    void setUp() {
        hoy = LocalDate.of(2026, 8, 1);
        billetera = new BilleteraVirtual(10000, () -> hoy);
        billetera.acreditar(25000);
    }

    @Test
    @DisplayName("Descuenta saldo y cupo diario al pagar")
    void pagoValido() {
        billetera.pagar(4000);
        assertEquals(21000, billetera.saldoCentavos());
        assertEquals(6000, billetera.cupoDisponibleHoy());
    }

    @Test
    @DisplayName("Impide superar el límite diario aunque haya saldo suficiente")
    void limiteDiarioSuperado() {
        billetera.pagar(7000);
        assertThrows(IllegalStateException.class, () -> billetera.pagar(3001));
        assertEquals(18000, billetera.saldoCentavos());
    }

    @Test
    @DisplayName("Reinicia el cupo diario al cambiar de fecha")
    void reiniciaAlCambiarDia() {
        billetera.pagar(10000);
        assertEquals(0, billetera.cupoDisponibleHoy());
        hoy = hoy.plusDays(1);
        assertEquals(10000, billetera.cupoDisponibleHoy());
        assertDoesNotThrow(() -> billetera.pagar(5000));
    }

    @Test
    @DisplayName("Impide pagar más que el saldo disponible")
    void saldoInsuficiente() {
        BilleteraVirtual b = new BilleteraVirtual(50000, () -> hoy);
        b.acreditar(1000);
        assertThrows(IllegalStateException.class, () -> b.pagar(1500));
    }
}
