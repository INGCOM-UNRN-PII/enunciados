package ar.unrn;

import java.util.Optional;

public class ReglaMontoMaximo implements ReglaPedido {
    private final double maximo;

    public ReglaMontoMaximo(double maximo) {
        if (maximo < 0) throw new IllegalArgumentException("Máximo inválido");
        this.maximo = maximo;
    }

    @Override
    public Optional<String> validar(Pedido pedido) {
        return pedido.monto() <= maximo ? Optional.empty() : Optional.of("Monto excede el límite");
    }
}
