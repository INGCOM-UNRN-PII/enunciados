package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import static org.junit.jupiter.api.Assertions.*;

class CuponDescuentoTest {
    @Test
    @DisplayName("Aplica descuento y descuenta usos hasta agotarse")
    void usosYDescuento() {
        LocalDate vto = LocalDate.of(2026, 12, 31);
        CuponDescuento cupon = new CuponDescuento("promo20", 20, 2, vto);
        assertEquals(8000, cupon.aplicar(10000, vto));
        assertEquals(1, cupon.usosRestantes());
        assertEquals(4000, cupon.aplicar(5000, vto.minusDays(1)));
        assertEquals(0, cupon.usosRestantes());
        assertFalse(cupon.esValidoEn(vto));
        assertThrows(IllegalStateException.class, () -> cupon.aplicar(1000, vto));
    }

    @Test
    @DisplayName("Cupón vencido no es válido")
    void vencimiento() {
        LocalDate vto = LocalDate.of(2026, 6, 1);
        CuponDescuento cupon = new CuponDescuento("VERANO", 10, 5, vto);
        assertFalse(cupon.esValidoEn(vto.plusDays(1)));
        assertThrows(IllegalStateException.class, () -> cupon.aplicar(1000, vto.plusDays(1)));
    }

    @Test
    @DisplayName("Valida parámetros de construcción")
    void validacionesConstructor() {
        LocalDate vto = LocalDate.of(2026, 6, 1);
        assertThrows(IllegalArgumentException.class, () -> new CuponDescuento(" ", 10, 1, vto));
        assertThrows(IllegalArgumentException.class, () -> new CuponDescuento("A", 0, 1, vto));
        assertThrows(IllegalArgumentException.class, () -> new CuponDescuento("A", 101, 1, vto));
        assertThrows(IllegalArgumentException.class, () -> new CuponDescuento("A", 10, 0, vto));
    }

    @Test
    @DisplayName("Rechaza monto negativo sin consumir usos")
    void montoNegativoNoConsume() {
        LocalDate vto = LocalDate.of(2026, 6, 1);
        CuponDescuento cupon = new CuponDescuento("A", 10, 1, vto);
        assertThrows(IllegalArgumentException.class, () -> cupon.aplicar(-100, vto));
        assertEquals(1, cupon.usosRestantes());
    }
}
