package ar.unrn;

import java.util.Map;
import java.util.TreeMap;
import java.util.stream.Collectors;

public class SerializadorCsv implements SerializadorRegistro {
    @Override
    public String serializar(Map<String, String> datos) {
        if (datos == null) {
            throw new IllegalArgumentException("Los datos no pueden ser nulos");
        }
        return new TreeMap<>(datos).values().stream()
                .collect(Collectors.joining(","));
    }
}
