package ar.unrn;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MaquinaExpendedoraTest {

    private MaquinaExpendedora maquina;

    @BeforeEach
    void setUp() {
        maquina = new MaquinaExpendedora();
        maquina.cargarProducto("A1", 150, 1);
    }

    @Test
    @DisplayName("Compra con pago exacto devuelve vuelto 0 y agota stock")
    void compraExactaYAgotaStock() {
        maquina.insertarMoneda(100);
        maquina.insertarMoneda(50);
        assertEquals(0, maquina.comprar("A1"));
        maquina.insertarMoneda(200);
        assertThrows(IllegalStateException.class, () -> maquina.comprar("A1"));
    }

    @Test
    @DisplayName("Compra con excedente devuelve el vuelto correcto y reinicia saldo")
    void devuelveVueltoYReiniciaSaldo() {
        maquina.insertarMoneda(200);
        assertEquals(50, maquina.comprar("A1"));
        assertEquals(0, maquina.cancelarYDevolver());
    }

    @Test
    @DisplayName("Saldo insuficiente no descuenta stock ni pierde el saldo ingresado")
    void saldoInsuficienteConservaEstado() {
        maquina.insertarMoneda(100);
        assertThrows(IllegalStateException.class, () -> maquina.comprar("A1"));
        assertEquals(100, maquina.cancelarYDevolver());
    }

    @Test
    @DisplayName("Rechaza monedas no positivas")
    void rechazaMonedaInvalida() {
        assertThrows(IllegalArgumentException.class, () -> maquina.insertarMoneda(0));
    }
}
