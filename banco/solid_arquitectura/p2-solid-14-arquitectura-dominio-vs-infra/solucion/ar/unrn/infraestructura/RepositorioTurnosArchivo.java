package ar.unrn.infraestructura;

import ar.unrn.dominio.*;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class RepositorioTurnosArchivo implements RepositorioTurnos {
    private final Path archivo;

    public RepositorioTurnosArchivo(Path archivo) {
        this.archivo = Objects.requireNonNull(archivo);
    }

    @Override
    public void guardar(Turno turno) {
        String linea = turno.paciente() + ";" + turno.fechaHora().toString() + System.lineSeparator();
        try {
            Files.writeString(archivo, linea, StandardCharsets.UTF_8,
                    StandardOpenOption.CREATE, StandardOpenOption.APPEND);
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    @Override
    public boolean existeEnHorario(LocalDateTime fechaHora) {
        return listarTodos().stream().anyMatch(t -> t.fechaHora().equals(fechaHora));
    }

    @Override
    public List<Turno> listarTodos() {
        if (!Files.exists(archivo)) {
            return List.of();
        }
        try {
            List<String> lineas = Files.readAllLines(archivo, StandardCharsets.UTF_8);
            List<Turno> res = new ArrayList<>();
            for (String l : lineas) {
                if (!l.isBlank()) {
                    String[] p = l.split(";", 2);
                    res.add(new Turno(p[0], LocalDateTime.parse(p[1])));
                }
            }
            return List.copyOf(res);
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }
}
