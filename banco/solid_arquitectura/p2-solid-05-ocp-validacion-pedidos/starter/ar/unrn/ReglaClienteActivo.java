package ar.unrn;
import java.util.Optional;
public class ReglaClienteActivo implements ReglaPedido {
    @Override public Optional<String> validar(Pedido pedido) { throw new UnsupportedOperationException("Completar"); }
}
