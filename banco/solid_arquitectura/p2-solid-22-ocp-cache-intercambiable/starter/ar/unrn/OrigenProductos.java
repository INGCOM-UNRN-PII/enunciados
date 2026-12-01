package ar.unrn;

import java.util.Optional;

public interface OrigenProductos {
    Optional<String> buscarNombre(String sku);
}
