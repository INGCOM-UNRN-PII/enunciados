package ar.unrn;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ProcesadorPedidosTest {

    static class NotificadorSpy implements Notificador {
        record Envio(String destinatario, String mensaje) {}
        final List<Envio> envios = new ArrayList<>();

        @Override
        public void enviar(String destinatario, String mensaje) {
            envios.add(new Envio(destinatario, mensaje));
        }
    }

    private NotificadorSpy spy;
    private ProcesadorPedidos procesador;
    private Pedido pedido;

    @BeforeEach
    void setUp() {
        spy = new NotificadorSpy();
        procesador = new ProcesadorPedidos(spy);
        pedido = new Pedido("P-100", "cliente@unrn.edu.ar", 4500.0);
    }

    @Test
    @DisplayName("Confirmar cambia estado y notifica una sola vez con el mensaje esperado")
    void confirmaYNotifica() {
        procesador.confirmar(pedido);
        assertAll(
            () -> assertEquals(EstadoPedido.CONFIRMADO, pedido.estado()),
            () -> assertEquals(1, spy.envios.size()),
            () -> assertEquals("cliente@unrn.edu.ar", spy.envios.get(0).destinatario()),
            () -> assertEquals("Pedido P-100 confirmado por $4500.0", spy.envios.get(0).mensaje())
        );
    }

    @Test
    @DisplayName("Cancelar cambia estado y envía motivo")
    void cancelaYNotifica() {
        procesador.cancelar(pedido, "Sin stock");
        assertEquals(EstadoPedido.CANCELADO, pedido.estado());
        assertEquals("Pedido P-100 cancelado: Sin stock", spy.envios.get(0).mensaje());
    }

    @Test
    @DisplayName("Si falla la transición de estado, no se envía ninguna notificación")
    void noNotificaSiFallaTransicion() {
        procesador.confirmar(pedido);
        assertThrows(IllegalStateException.class, () -> procesador.cancelar(pedido, "Tarde"));
        assertEquals(1, spy.envios.size());
    }

    @Test
    @DisplayName("Rechaza motivo vacío al cancelar sin cambiar estado")
    void rechazaMotivoVacio() {
        assertThrows(IllegalArgumentException.class, () -> procesador.cancelar(pedido, "  "));
        assertEquals(EstadoPedido.PENDIENTE, pedido.estado());
        assertTrue(spy.envios.isEmpty());
    }
}
