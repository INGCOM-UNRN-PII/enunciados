package ar.unrn;

import java.util.ArrayList;
import java.util.List;

public abstract class ImportadorDatos<T> {
    public final List<T> importar(List<String> lineas) {
        if (lineas == null) throw new IllegalArgumentException("Líneas nulas");
        List<T> resultado = new ArrayList<>();
        for (String linea : lineas) {
            if (linea == null || linea.isBlank()) continue;
            if (!validarLinea(linea)) {
                throw new IllegalArgumentException("Línea inválida: " + linea);
            }
            resultado.add(parsearLinea(linea));
        }
        return List.copyOf(resultado);
    }

    protected abstract boolean validarLinea(String linea);
    protected abstract T parsearLinea(String linea);
}
