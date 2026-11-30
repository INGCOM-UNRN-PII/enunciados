package ar.unrn;

import java.util.Objects;

public class ServicioPedidos {
    private final PuertoRepositorioOrdenes repo;
    private final PuertoNotificacion notificador;

    public ServicioPedidos(PuertoRepositorioOrdenes repo, PuertoNotificacion notificador) {
        this.repo = Objects.requireNonNull(repo);
        this.notificador = Objects.requireNonNull(notificador);
    }

    public void confirmar(OrdenCompra orden) {
        if (orden == null || orden.id() == null || orden.id().isBlank() ||
            orden.emailCliente() == null || orden.emailCliente().isBlank() || orden.monto() <= 0) {
            throw new IllegalArgumentException("Orden inválida");
        }
        repo.guardar(orden);
        notificador.notificar(orden.emailCliente(), "Orden " + orden.id() + " confirmada");
    }
}
