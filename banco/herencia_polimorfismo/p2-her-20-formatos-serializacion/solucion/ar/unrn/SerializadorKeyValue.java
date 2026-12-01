package ar.unrn;

import java.util.Map;
import java.util.TreeMap;
import java.util.stream.Collectors;

public class SerializadorKeyValue implements SerializadorRegistro {
    @Override
    public String serializar(Map<String, String> datos) {
        if (datos == null) {
            throw new IllegalArgumentException("Los datos no pueden ser nulos");
        }
        return new TreeMap<>(datos).entrySet().stream()
                .map(e -> e.getKey() + "=" + e.getValue())
                .collect(Collectors.joining("\n"));
    }
}
