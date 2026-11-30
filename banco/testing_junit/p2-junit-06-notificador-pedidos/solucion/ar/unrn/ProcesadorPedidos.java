package ar.unrn;

import java.util.Objects;

public class ProcesadorPedidos {
    private final Notificador notificador;

    public ProcesadorPedidos(Notificador notificador) {
        this.notificador = Objects.requireNonNull(notificador);
    }

    public void confirmar(Pedido pedido) {
        Objects.requireNonNull(pedido);
        pedido.confirmar();
        notificador.enviar(pedido.emailCliente(), "Pedido " + pedido.id() + " confirmado por $" + pedido.monto());
    }

    public void cancelar(Pedido pedido, String motivo) {
        Objects.requireNonNull(pedido);
        if (motivo == null || motivo.isBlank()) {
            throw new IllegalArgumentException("Motivo obligatorio");
        }
        pedido.cancelar();
        notificador.enviar(pedido.emailCliente(), "Pedido " + pedido.id() + " cancelado: " + motivo);
    }
}
