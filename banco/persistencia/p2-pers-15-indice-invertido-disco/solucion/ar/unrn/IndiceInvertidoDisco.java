package ar.unrn;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;

public class IndiceInvertidoDisco {
    private final Path archivoIndice;
    private final Map<String, Set<String>> indice = new TreeMap<>();

    public IndiceInvertidoDisco(Path archivoIndice) throws IOException {
        this.archivoIndice = Objects.requireNonNull(archivoIndice);
        if (Files.exists(archivoIndice)) {
            cargar();
        }
    }

    private void cargar() throws IOException {
        for (String linea : Files.readAllLines(archivoIndice, StandardCharsets.UTF_8)) {
            if (linea.isBlank()) continue;
            int eq = linea.indexOf('=');
            if (eq <= 0) continue;
            String termino = linea.substring(0, eq);
            String docsStr = linea.substring(eq + 1);
            Set<String> docs = new TreeSet<>();
            for (String d : docsStr.split(",")) {
                if (!d.isBlank()) docs.add(d);
            }
            indice.put(termino, docs);
        }
    }

    public void indexar(String docId, String contenido) throws IOException {
        if (docId == null || docId.isBlank() || contenido == null) {
            throw new IllegalArgumentException("Documento inválido");
        }
        String[] tokens = contenido.toLowerCase(Locale.ROOT).split("[^a-zA-Z0-9áéíóúñÁÉÍÓÚÑ]+");
        for (String t : tokens) {
            if (!t.isBlank()) {
                indice.computeIfAbsent(t, k -> new TreeSet<>()).add(docId);
            }
        }
        guardar();
    }

    private void guardar() throws IOException {
        if (archivoIndice.getParent() != null) {
            Files.createDirectories(archivoIndice.getParent());
        }
        List<String> lineas = new ArrayList<>();
        for (Map.Entry<String, Set<String>> e : indice.entrySet()) {
            lineas.add(e.getKey() + "=" + String.join(",", e.getValue()));
        }
        Files.write(archivoIndice, lineas, StandardCharsets.UTF_8);
    }

    public Set<String> buscarTodos(List<String> palabras) {
        if (palabras == null || palabras.isEmpty()) return Set.of();
        Set<String> resultado = null;
        for (String p : palabras) {
            String norm = p.toLowerCase(Locale.ROOT).trim();
            Set<String> docs = indice.getOrDefault(norm, Set.of());
            if (resultado == null) {
                resultado = new TreeSet<>(docs);
            } else {
                resultado.retainAll(docs);
            }
        }
        return resultado == null ? Set.of() : Set.copyOf(resultado);
    }
}
