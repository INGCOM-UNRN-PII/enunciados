package ar.unrn;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

public class RegistroEventos {
    private final Path archivo;

    public RegistroEventos(Path archivo) {
        if (archivo == null) {
            throw new IllegalArgumentException("El archivo no puede ser nulo");
        }
        this.archivo = archivo;
    }

    public void registrar(String tipo, String mensaje) {
        if (tipo == null || tipo.isBlank() || tipo.contains("|") || tipo.contains("\n")) {
            throw new IllegalArgumentException("Tipo de evento inválido");
        }
        if (mensaje == null || mensaje.isBlank() || mensaje.contains("|") || mensaje.contains("\n")) {
            throw new IllegalArgumentException("Mensaje de evento inválido");
        }
        String linea = Instant.now() + "|" + tipo.trim() + "|" + mensaje.trim() + System.lineSeparator();
        try {
            if (archivo.getParent() != null) {
                Files.createDirectories(archivo.getParent());
            }
            Files.writeString(archivo, linea, StandardCharsets.UTF_8,
                    StandardOpenOption.CREATE, StandardOpenOption.APPEND);
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    public List<EventoLog> leerTodos() {
        if (Files.notExists(archivo)) {
            return List.of();
        }
        try {
            List<String> lineas = Files.readAllLines(archivo, StandardCharsets.UTF_8);
            List<EventoLog> eventos = new ArrayList<>();
            for (String linea : lineas) {
                if (linea.isBlank()) continue;
                String[] partes = linea.split("\\|", 3);
                if (partes.length != 3) {
                    throw new IllegalStateException("Línea de log corrupta: " + linea);
                }
                eventos.add(new EventoLog(Instant.parse(partes[0]), partes[1], partes[2]));
            }
            return eventos;
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    public List<EventoLog> filtrarPorTipo(String tipo) {
        if (tipo == null) return List.of();
        return leerTodos().stream()
                .filter(e -> e.tipo().equals(tipo))
                .toList();
    }

    public int cantidadEventos() {
        return leerTodos().size();
    }
}
