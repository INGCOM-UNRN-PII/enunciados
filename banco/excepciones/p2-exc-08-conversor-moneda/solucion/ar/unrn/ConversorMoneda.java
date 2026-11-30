package ar.unrn;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

public class ConversorMoneda {
    private final Map<String, Double> tasas = new HashMap<>();

    public void registrarTasa(String codigo, double tasaRespectoBase) {
        if (codigo == null || codigo.isBlank()) {
            throw new IllegalArgumentException("Código inválido");
        }
        if (Double.isNaN(tasaRespectoBase) || Double.isInfinite(tasaRespectoBase) || tasaRespectoBase <= 0) {
            throw new TasaInvalidaException("Tasa inválida: " + tasaRespectoBase);
        }
        tasas.put(codigo.trim().toUpperCase(Locale.ROOT), tasaRespectoBase);
    }

    public double convertir(double monto, String origen, String destino) throws MonedaNoSoportadaException {
        if (monto < 0) {
            throw new IllegalArgumentException("Monto negativo");
        }
        String o = origen == null ? "" : origen.trim().toUpperCase(Locale.ROOT);
        String d = destino == null ? "" : destino.trim().toUpperCase(Locale.ROOT);
        if (!tasas.containsKey(o)) {
            throw new MonedaNoSoportadaException("Moneda no soportada: " + origen);
        }
        if (!tasas.containsKey(d)) {
            throw new MonedaNoSoportadaException("Moneda no soportada: " + destino);
        }
        return monto * tasas.get(o) / tasas.get(d);
    }
}
