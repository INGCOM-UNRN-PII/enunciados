package ar.unrn;

import java.util.*;

public class ContadorFrecuencias<T> {
    private final Map<T, Integer> conteos = new LinkedHashMap<>();

    public void registrar(T elemento) {
        Objects.requireNonNull(elemento, "Elemento obligatorio");
        conteos.merge(elemento, 1, Integer::sum);
    }

    public void registrarTodos(Iterable<? extends T> elementos) {
        Objects.requireNonNull(elementos);
        for (T e : elementos) {
            registrar(e);
        }
    }

    public int frecuenciaDe(T elemento) {
        return conteos.getOrDefault(elemento, 0);
    }

    public Optional<T> masFrecuente() {
        return conteos.entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey);
    }
}
