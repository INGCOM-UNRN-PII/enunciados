package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class PedidosDipTest {
    @Test
    @DisplayName("Confirma orden guardándola y notificando mediante adaptadores en memoria")
    void confirmaOrden() {
        RepositorioOrdenesMemoria repo = new RepositorioOrdenesMemoria();
        NotificadorEnMemoria notif = new NotificadorEnMemoria();
        ServicioPedidos srv = new ServicioPedidos(repo, notif);

        srv.confirmar(new OrdenCompra("ORD-1", "cli@unrn.edu.ar", 500.0));
        assertTrue(repo.buscar("ORD-1").isPresent());
        assertEquals(List.of("PARA:cli@unrn.edu.ar|Orden ORD-1 confirmada"), notif.mensajesEnviados());
    }

    @Test
    @DisplayName("Rechaza orden inválida sin guardar ni notificar")
    void rechazaOrdenInvalida() {
        RepositorioOrdenesMemoria repo = new RepositorioOrdenesMemoria();
        NotificadorEnMemoria notif = new NotificadorEnMemoria();
        ServicioPedidos srv = new ServicioPedidos(repo, notif);

        assertThrows(IllegalArgumentException.class, () -> srv.confirmar(new OrdenCompra("ORD-2", "a@b.com", 0)));
        assertTrue(repo.buscar("ORD-2").isEmpty());
        assertTrue(notif.mensajesEnviados().isEmpty());
    }

    @Test
    @DisplayName("Acepta cualquier implementación de PuertoNotificacion")
    void desacopladoDeImplementacion() {
        int[] llamadas = {0};
        ServicioPedidos srv = new ServicioPedidos(new RepositorioOrdenesMemoria(), (d, m) -> llamadas[0]++);
        srv.confirmar(new OrdenCompra("ORD-3", "x@y.com", 10));
        assertEquals(1, llamadas[0]);
    }

    @Test
    @DisplayName("No permite dependencias nulas")
    void dependenciasNoNulas() {
        assertThrows(NullPointerException.class, () -> new ServicioPedidos(null, new NotificadorEnMemoria()));
    }
}
