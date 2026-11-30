package ar.unrn;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ControlStockTest {

    private ControlStock stock;

    @BeforeEach
    void setUp() {
        stock = new ControlStock();
        stock.ingresar("SKU-1", 10);
    }

    @Test
    @DisplayName("Flujo completo de reserva y confirmación mantiene consistencia")
    void reservaYConfirmacion() {
        stock.reservar("SKU-1", 4);
        assertAll(
            () -> assertEquals(6, stock.disponible("SKU-1")),
            () -> assertEquals(4, stock.reservado("SKU-1"))
        );
        stock.confirmarReserva("SKU-1", 4);
        assertAll(
            () -> assertEquals(6, stock.disponible("SKU-1")),
            () -> assertEquals(0, stock.reservado("SKU-1"))
        );
    }

    @Test
    @DisplayName("Liberar reserva devuelve unidades al stock disponible")
    void liberarReserva() {
        stock.reservar("SKU-1", 5);
        stock.liberarReserva("SKU-1", 3);
        assertAll(
            () -> assertEquals(8, stock.disponible("SKU-1")),
            () -> assertEquals(2, stock.reservado("SKU-1"))
        );
    }

    @Test
    @DisplayName("No permite reservar más que el stock disponible")
    void stockInsuficiente() {
        assertThrows(IllegalStateException.class, () -> stock.reservar("SKU-1", 11));
        assertEquals(10, stock.disponible("SKU-1"));
        assertEquals(0, stock.reservado("SKU-1"));
    }

    @Test
    @DisplayName("Rechaza cantidades no positivas y SKU inválido")
    void rechazaParametrosInvalidos() {
        assertThrows(IllegalArgumentException.class, () -> stock.ingresar("", 5));
        assertThrows(IllegalArgumentException.class, () -> stock.reservar("SKU-1", 0));
    }
}
