package ar.unrn;

import java.util.Optional;

public interface ReglaPedido {
    Optional<String> validar(Pedido pedido);
}
