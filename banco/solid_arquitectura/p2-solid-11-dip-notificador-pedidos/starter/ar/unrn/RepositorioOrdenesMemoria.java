package ar.unrn;
import java.util.Optional;
public class RepositorioOrdenesMemoria implements PuertoRepositorioOrdenes {
    @Override public void guardar(OrdenCompra orden) { throw new UnsupportedOperationException("Completar"); }
    @Override public Optional<OrdenCompra> buscar(String id) { throw new UnsupportedOperationException("Completar"); }
}
