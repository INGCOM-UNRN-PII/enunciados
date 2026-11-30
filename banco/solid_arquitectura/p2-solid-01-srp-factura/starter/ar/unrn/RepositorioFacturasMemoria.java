package ar.unrn;

import java.util.List;
import java.util.Optional;

public class RepositorioFacturasMemoria implements RepositorioFacturas {
    @Override
    public void guardar(Factura factura) { throw new UnsupportedOperationException("Completar"); }
    @Override
    public Optional<Factura> buscarPorNumero(String numero) { throw new UnsupportedOperationException("Completar"); }
    @Override
    public List<Factura> listarTodas() { throw new UnsupportedOperationException("Completar"); }
}
