package ar.unrn;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class CachePersistente {
    private final Path snapshot;
    private final Path wal;
    private final Map<String, String> datos = new LinkedHashMap<>();

    public CachePersistente(Path snapshot, Path wal) {
        if (snapshot == null || wal == null) {
            throw new IllegalArgumentException("Rutas obligatorias");
        }
        this.snapshot = snapshot;
        this.wal = wal;
        recuperar();
    }

    private void recuperar() {
        try {
            if (Files.exists(snapshot)) {
                for (String linea : Files.readAllLines(snapshot, StandardCharsets.UTF_8)) {
                    if (linea.isEmpty()) continue;
                    String[] p = linea.split("\t", 2);
                    if (p.length == 2) {
                        datos.put(p[0], p[1]);
                    }
                }
            }
            if (Files.exists(wal)) {
                for (String linea : Files.readAllLines(wal, StandardCharsets.UTF_8)) {
                    if (linea.isEmpty()) continue;
                    String[] p = linea.split("\t", 3);
                    if ("PUT".equals(p[0]) && p.length == 3) {
                        datos.put(p[1], p[2]);
                    } else if ("DEL".equals(p[0]) && p.length >= 2) {
                        datos.remove(p[1]);
                    }
                }
            }
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    public void poner(String clave, String valor) {
        if (clave == null || clave.isBlank() || valor == null || clave.contains("\t") || valor.contains("\n")) {
            throw new IllegalArgumentException("Clave o valor inválido");
        }
        datos.put(clave, valor);
        appendWal("PUT\t" + clave + "\t" + valor);
    }

    public boolean eliminar(String clave) {
        if (clave == null || !datos.containsKey(clave)) {
            return false;
        }
        datos.remove(clave);
        appendWal("DEL\t" + clave);
        return true;
    }

    public Optional<String> obtener(String clave) {
        return clave == null ? Optional.empty() : Optional.ofNullable(datos.get(clave));
    }

    public int tamanio() {
        return datos.size();
    }

    public void compactarSnapshot() {
        List<String> lineas = new ArrayList<>(datos.size());
        for (Map.Entry<String, String> e : datos.entrySet()) {
            lineas.add(e.getKey() + "\t" + e.getValue());
        }
        try {
            if (snapshot.getParent() != null) {
                Files.createDirectories(snapshot.getParent());
            }
            Files.write(snapshot, lineas, StandardCharsets.UTF_8);
            Files.deleteIfExists(wal);
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    private void appendWal(String linea) {
        try {
            if (wal.getParent() != null) {
                Files.createDirectories(wal.getParent());
            }
            Files.writeString(wal, linea + System.lineSeparator(), StandardCharsets.UTF_8,
                    StandardOpenOption.CREATE, StandardOpenOption.APPEND);
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }
}
