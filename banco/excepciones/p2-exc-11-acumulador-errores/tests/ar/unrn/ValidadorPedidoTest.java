package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class ValidadorPedidoTest {
    @Test
    @DisplayName("Pedido válido no lanza excepción")
    void pedidoValido() {
        assertDoesNotThrow(() -> ValidadorPedido.validar("Ana", 2, 1500.0));
    }

    @Test
    @DisplayName("Acumula todos los errores cuando fallan múltiples reglas")
    void multiplesErrores() {
        ValidacionMultipleException ex = assertThrows(ValidacionMultipleException.class,
            () -> ValidadorPedido.validar(" ", 0, -10.0));
        assertEquals(List.of("Cliente obligatorio", "Cantidad debe ser positiva", "Total no puede ser negativo"),
            ex.errores());
    }

    @Test
    @DisplayName("Reporta un único error cuando falla una sola regla")
    void unSoloError() {
        ValidacionMultipleException ex = assertThrows(ValidacionMultipleException.class,
            () -> ValidadorPedido.validar("Juan", 0, 100.0));
        assertEquals(List.of("Cantidad debe ser positiva"), ex.errores());
    }

    @Test
    @DisplayName("Permite total igual a cero")
    void totalCeroValido() {
        assertDoesNotThrow(() -> ValidadorPedido.validar("Juan", 1, 0.0));
    }
}
