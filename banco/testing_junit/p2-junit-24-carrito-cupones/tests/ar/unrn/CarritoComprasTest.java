package ar.unrn;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class CarritoComprasTest {

    private final LocalDate hoy = LocalDate.of(2026, 7, 15);
    private CarritoCompras carrito;

    @BeforeEach
    void setUp() {
        carrito = new CarritoCompras(() -> hoy);
    }

    @Nested
    @DisplayName("Estado inicial vacío")
    class Vacio {
        @Test
        @DisplayName("Subtotal y total son 0")
        void totalesEnCero() {
            assertEquals(0.0, carrito.subtotal(), 1e-6);
            assertEquals(0.0, carrito.total(), 1e-6);
        }

        @Test
        @DisplayName("Rechaza ítems inválidos")
        void itemInvalido() {
            assertThrows(IllegalArgumentException.class, () -> carrito.agregarItem("", 10, 1));
            assertThrows(IllegalArgumentException.class, () -> carrito.agregarItem("Pan", 0, 1));
            assertThrows(IllegalArgumentException.class, () -> carrito.agregarItem("Pan", 10, 0));
        }
    }

    @Nested
    @DisplayName("Con ítems y cupones")
    class ConItems {
        @BeforeEach
        void cargarItems() {
            carrito.agregarItem("Teclado", 500.0, 2);
        }

        @Test
        @DisplayName("Aplica cupón vigente el día exacto de vencimiento")
        void cuponVigenteEnBorde() {
            Cupon cupon = new Cupon("DESC20", 20, 1000.0, hoy);
            carrito.aplicarCupon(cupon);
            assertEquals(1000.0, carrito.subtotal(), 1e-6);
            assertEquals(800.0, carrito.total(), 1e-6);
        }

        @Test
        @DisplayName("Rechaza cupón vencido o con mínimo no alcanzado")
        void cuponInvalidoPorEstado() {
            Cupon vencido = new Cupon("OLD", 10, 0.0, hoy.minusDays(1));
            assertThrows(IllegalStateException.class, () -> carrito.aplicarCupon(vencido));

            Cupon minimoAlto = new Cupon("BIG", 10, 1500.0, hoy.plusDays(5));
            assertThrows(IllegalStateException.class, () -> carrito.aplicarCupon(minimoAlto));
        }
    }
}
