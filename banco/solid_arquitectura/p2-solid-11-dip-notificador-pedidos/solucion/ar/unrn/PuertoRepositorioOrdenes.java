package ar.unrn;
import java.util.Optional;
public interface PuertoRepositorioOrdenes {
    void guardar(OrdenCompra orden);
    Optional<OrdenCompra> buscar(String id);
}
