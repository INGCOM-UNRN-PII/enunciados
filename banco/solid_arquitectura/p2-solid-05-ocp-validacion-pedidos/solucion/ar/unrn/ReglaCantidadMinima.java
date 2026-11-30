package ar.unrn;

import java.util.Optional;

public class ReglaCantidadMinima implements ReglaPedido {
    private final int minimo;

    public ReglaCantidadMinima(int minimo) {
        if (minimo <= 0) throw new IllegalArgumentException("Mínimo inválido");
        this.minimo = minimo;
    }

    @Override
    public Optional<String> validar(Pedido pedido) {
        return pedido.cantidadItems() >= minimo ? Optional.empty() : Optional.of("Cantidad insuficiente");
    }
}
