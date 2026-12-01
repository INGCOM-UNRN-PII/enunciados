package ar.unrn;

import java.io.IOException;
import java.nio.file.Path;
import java.util.List;

public class InventarioService {

    public void ingresar(String deposito, String sku, int cantidad) {
        throw new UnsupportedOperationException("Completar");
    }

    public int stockEn(String deposito, String sku) {
        throw new UnsupportedOperationException("Completar");
    }

    public int stockTotal(String sku) {
        throw new UnsupportedOperationException("Completar");
    }

    public void transferir(String origen, String destino, String sku, int cantidad) {
        throw new UnsupportedOperationException("Completar");
    }

    public List<String> skusBajoStock(int umbralMinimo) {
        throw new UnsupportedOperationException("Completar");
    }

    public void generarReporte(Path destino) throws IOException {
        throw new UnsupportedOperationException("Completar");
    }
}
