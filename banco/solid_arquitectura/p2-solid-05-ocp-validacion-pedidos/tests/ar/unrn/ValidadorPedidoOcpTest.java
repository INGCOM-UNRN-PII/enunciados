package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.util.List;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;

public class ValidadorPedidoOcpTest {
    @Test
    @DisplayName("Pedido válido pasa todas las reglas")
    void pedidoValido() {
        ValidadorPedido val = new ValidadorPedido(List.of(
                new ReglaClienteActivo(), new ReglaCantidadMinima(1), new ReglaMontoMaximo(5000)));
        ResultadoValidacion res = val.validar(new Pedido("P1", 1200, 3, true));
        assertTrue(res.esValido());
        assertTrue(res.errores().isEmpty());
    }

    @Test
    @DisplayName("Acumula múltiples errores cuando fallan varias reglas")
    void acumulaErrores() {
        ValidadorPedido val = new ValidadorPedido(List.of(
                new ReglaClienteActivo(), new ReglaCantidadMinima(2), new ReglaMontoMaximo(500)));
        ResultadoValidacion res = val.validar(new Pedido("P2", 1000, 1, false));
        assertFalse(res.esValido());
        assertEquals(3, res.errores().size());
    }

    @Test
    @DisplayName("Permite agregar nuevas reglas sin modificar ValidadorPedido")
    void reglaCustom() {
        ReglaPedido montoPositivo = p -> p.monto() > 0 ? Optional.empty() : Optional.of("Monto debe ser positivo");
        ValidadorPedido val = new ValidadorPedido(List.of(montoPositivo));
        assertFalse(val.validar(new Pedido("P3", 0, 1, true)).esValido());
    }

    @Test
    @DisplayName("Valida parámetros de reglas")
    void parametrosInvalidos() {
        assertThrows(IllegalArgumentException.class, () -> new ReglaCantidadMinima(0));
        assertThrows(IllegalArgumentException.class, () -> new ReglaMontoMaximo(-1));
    }
}
