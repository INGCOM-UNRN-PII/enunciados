package ar.unrn;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class RepositorioTareasArchivo {
    private final Path archivo;
    private long siguienteId = 1;
    private final Map<Long, Tarea> tareas = new LinkedHashMap<>();

    public RepositorioTareasArchivo(Path archivo) {
        if (archivo == null) {
            throw new IllegalArgumentException("El archivo no puede ser nulo");
        }
        this.archivo = archivo;
        cargar();
    }

    public Tarea crear(String descripcion) {
        if (descripcion == null || descripcion.isBlank() || descripcion.contains("\n")) {
            throw new IllegalArgumentException("Descripción inválida");
        }
        Tarea nueva = new Tarea(siguienteId++, descripcion.trim(), false);
        tareas.put(nueva.id(), nueva);
        guardar();
        return nueva;
    }

    public List<Tarea> listar() {
        return new ArrayList<>(tareas.values());
    }

    public Optional<Tarea> buscarPorId(long id) {
        return Optional.ofNullable(tareas.get(id));
    }

    public boolean marcarCompletada(long id) {
        Tarea t = tareas.get(id);
        if (t == null) {
            return false;
        }
        tareas.put(id, new Tarea(t.id(), t.descripcion(), true));
        guardar();
        return true;
    }

    public boolean eliminar(long id) {
        if (tareas.remove(id) == null) {
            return false;
        }
        guardar();
        return true;
    }

    private void cargar() {
        if (Files.notExists(archivo)) {
            return;
        }
        try {
            List<String> lineas = Files.readAllLines(archivo, StandardCharsets.UTF_8);
            if (lineas.isEmpty()) return;
            siguienteId = Long.parseLong(lineas.get(0).trim());
            for (int i = 1; i < lineas.size(); i++) {
                String l = lineas.get(i);
                if (l.isBlank()) continue;
                String[] partes = l.split("\t", 3);
                long id = Long.parseLong(partes[0]);
                boolean comp = Boolean.parseBoolean(partes[1]);
                String desc = partes[2];
                tareas.put(id, new Tarea(id, desc, comp));
            }
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    private void guardar() {
        List<String> lineas = new ArrayList<>();
        lineas.add(String.valueOf(siguienteId));
        for (Tarea t : tareas.values()) {
            lineas.add(t.id() + "\t" + t.completada() + "\t" + t.descripcion());
        }
        try {
            if (archivo.getParent() != null) {
                Files.createDirectories(archivo.getParent());
            }
            Files.write(archivo, lineas, StandardCharsets.UTF_8);
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }
}
