package ar.unrn;

import java.util.Optional;

public class ReglaClienteActivo implements ReglaPedido {
    @Override
    public Optional<String> validar(Pedido pedido) {
        return pedido.clienteActivo() ? Optional.empty() : Optional.of("El cliente no está activo");
    }
}
