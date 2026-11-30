package ar.unrn;

import java.util.List;
import java.util.Optional;

public interface RepositorioFacturas {
    void guardar(Factura factura);
    Optional<Factura> buscarPorNumero(String numero);
    List<Factura> listarTodas();
}
