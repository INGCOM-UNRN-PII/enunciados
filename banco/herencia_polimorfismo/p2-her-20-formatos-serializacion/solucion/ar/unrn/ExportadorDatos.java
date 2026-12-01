package ar.unrn;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class ExportadorDatos {
    private final SerializadorRegistro serializador;

    public ExportadorDatos(SerializadorRegistro serializador) {
        if (serializador == null) {
            throw new IllegalArgumentException("El serializador es obligatorio");
        }
        this.serializador = serializador;
    }

    public String exportarTodos(List<Map<String, String>> registros) {
        if (registros == null) {
            throw new IllegalArgumentException("La lista de registros no puede ser nula");
        }
        return registros.stream()
                .map(serializador::serializar)
                .collect(Collectors.joining("\n"));
    }
}
