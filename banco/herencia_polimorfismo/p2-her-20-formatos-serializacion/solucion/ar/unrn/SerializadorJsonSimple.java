package ar.unrn;

import java.util.Map;
import java.util.TreeMap;
import java.util.stream.Collectors;

public class SerializadorJsonSimple implements SerializadorRegistro {
    @Override
    public String serializar(Map<String, String> datos) {
        if (datos == null) {
            throw new IllegalArgumentException("Los datos no pueden ser nulos");
        }
        String cuerpo = new TreeMap<>(datos).entrySet().stream()
                .map(e -> "\"" + e.getKey() + "\":\"" + e.getValue() + "\"")
                .collect(Collectors.joining(","));
        return "{" + cuerpo + "}";
    }
}
