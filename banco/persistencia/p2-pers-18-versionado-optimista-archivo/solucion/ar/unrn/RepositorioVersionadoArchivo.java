package ar.unrn;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;

public class RepositorioVersionadoArchivo {
    private final Path archivo;
    private final Map<String, DocumentoVersionado> datos = new LinkedHashMap<>();

    public RepositorioVersionadoArchivo(Path archivo) throws IOException {
        this.archivo = Objects.requireNonNull(archivo);
        if (Files.exists(archivo)) {
            for (String linea : Files.readAllLines(archivo, StandardCharsets.UTF_8)) {
                if (linea.isBlank()) continue;
                String[] p = linea.split("\\|", 3);
                if (p.length == 3) {
                    datos.put(p[0], new DocumentoVersionado(p[0], p[2], Integer.parseInt(p[1])));
                }
            }
        }
    }

    public DocumentoVersionado crear(String id, String contenido) throws IOException {
        if (id == null || id.isBlank() || id.contains("|") || contenido == null || contenido.contains("\n")) {
            throw new IllegalArgumentException("Datos inválidos");
        }
        if (datos.containsKey(id)) {
            throw new IllegalStateException("ID duplicado: " + id);
        }
        DocumentoVersionado doc = new DocumentoVersionado(id, contenido, 1);
        datos.put(id, doc);
        guardar();
        return doc;
    }

    public Optional<DocumentoVersionado> leer(String id) {
        return Optional.ofNullable(datos.get(id));
    }

    public DocumentoVersionado actualizar(String id, String nuevoContenido, int versionEsperada) throws IOException {
        DocumentoVersionado actual = datos.get(id);
        if (actual == null) {
            throw new IllegalArgumentException("Documento inexistente: " + id);
        }
        if (actual.version() != versionEsperada) {
            throw new ConflictoVersionException("Esperada " + versionEsperada + " pero actual es " + actual.version());
        }
        DocumentoVersionado actualizado = new DocumentoVersionado(id, nuevoContenido, actual.version() + 1);
        datos.put(id, actualizado);
        guardar();
        return actualizado;
    }

    private void guardar() throws IOException {
        if (archivo.getParent() != null) Files.createDirectories(archivo.getParent());
        List<String> lineas = new ArrayList<>();
        for (DocumentoVersionado d : datos.values()) {
            lineas.add(d.id() + "|" + d.version() + "|" + d.contenido());
        }
        Files.write(archivo, lineas, StandardCharsets.UTF_8);
    }
}
