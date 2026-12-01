package ar.unrn;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;

public class InventarioService {
    private final Map<String, Map<String, Integer>> stockPorDeposito = new HashMap<>();
    private final Set<String> skusConocidos = new HashSet<>();

    public void ingresar(String deposito, String sku, int cantidad) {
        validarTexto(deposito);
        validarTexto(sku);
        if (cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad debe ser positiva");
        }
        skusConocidos.add(sku);
        stockPorDeposito.computeIfAbsent(deposito, k -> new HashMap<>())
                .merge(sku, cantidad, Integer::sum);
    }

    public int stockEn(String deposito, String sku) {
        Map<String, Integer> dep = stockPorDeposito.get(deposito);
        return dep == null ? 0 : dep.getOrDefault(sku, 0);
    }

    public int stockTotal(String sku) {
        int total = 0;
        for (Map<String, Integer> dep : stockPorDeposito.values()) {
            total += dep.getOrDefault(sku, 0);
        }
        return total;
    }

    public void transferir(String origen, String destino, String sku, int cantidad) {
        validarTexto(origen);
        validarTexto(destino);
        validarTexto(sku);
        if (origen.equals(destino) || cantidad <= 0) {
            throw new IllegalArgumentException("Parámetros de transferencia inválidos");
        }
        int disponible = stockEn(origen, sku);
        if (disponible < cantidad) {
            throw new StockInsuficienteException("Stock insuficiente en " + origen);
        }
        stockPorDeposito.get(origen).put(sku, disponible - cantidad);
        stockPorDeposito.computeIfAbsent(destino, k -> new HashMap<>())
                .merge(sku, cantidad, Integer::sum);
    }

    public List<String> skusBajoStock(int umbralMinimo) {
        List<String> res = new ArrayList<>();
        for (String sku : new TreeSet<>(skusConocidos)) {
            if (stockTotal(sku) < umbralMinimo) {
                res.add(sku);
            }
        }
        return List.copyOf(res);
    }

    public void generarReporte(Path destino) throws IOException {
        if (destino == null) {
            throw new IllegalArgumentException("Destino nulo");
        }
        List<String> lineas = new ArrayList<>();
        for (String sku : new TreeSet<>(skusConocidos)) {
            lineas.add(sku + "=" + stockTotal(sku));
        }
        Files.write(destino, lineas);
    }

    private void validarTexto(String s) {
        if (s == null || s.isBlank()) {
            throw new IllegalArgumentException("Texto inválido");
        }
    }
}
