package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MaquinaStateTest {
    @Test
    @DisplayName("Flujo normal de compra hasta agotar stock")
    void flujoCompleto() {
        MaquinaExpendedora m = new MaquinaExpendedora(1);
        assertEquals("SIN_MONEDA", m.nombreEstado());
        assertEquals("Moneda aceptada", m.insertarMoneda());
        assertEquals("CON_MONEDA", m.nombreEstado());
        assertEquals("Producto entregado", m.dispensar());
        assertEquals(0, m.stock());
        assertEquals("SIN_STOCK", m.nombreEstado());
    }

    @Test
    @DisplayName("Expulsar moneda vuelve a SIN_MONEDA")
    void expulsarMoneda() {
        MaquinaExpendedora m = new MaquinaExpendedora(3);
        m.insertarMoneda();
        assertEquals("Moneda devuelta", m.expulsarMoneda());
        assertEquals("SIN_MONEDA", m.nombreEstado());
        assertEquals(3, m.stock());
    }

    @Test
    @DisplayName("No permite dispensar sin moneda ni insertar doble moneda")
    void operacionesInvalidasPorEstado() {
        MaquinaExpendedora m = new MaquinaExpendedora(2);
        assertEquals("Inserte una moneda primero", m.dispensar());
        m.insertarMoneda();
        assertEquals("Ya hay una moneda insertada", m.insertarMoneda());
    }

    @Test
    @DisplayName("Máquina iniciada con stock 0 arranca en SIN_STOCK")
    void iniciaSinStock() {
        MaquinaExpendedora m = new MaquinaExpendedora(0);
        assertEquals("SIN_STOCK", m.nombreEstado());
        assertEquals("Máquina sin stock", m.insertarMoneda());
    }
}
