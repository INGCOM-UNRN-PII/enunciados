package ar.unrn;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.StandardOpenOption;
import java.util.*;

public class AlmacenLogCompactable {
    private final Path archivoLog;
    private final Map<String, String> estado = new LinkedHashMap<>();

    public AlmacenLogCompactable(Path archivoLog) throws IOException {
        this.archivoLog = Objects.requireNonNull(archivoLog);
        if (Files.exists(archivoLog)) {
            for (String linea : Files.readAllLines(archivoLog, StandardCharsets.UTF_8)) {
                if (linea.isBlank()) continue;
                String[] partes = linea.split("\\|", 3);
                if ("SET".equals(partes[0]) && partes.length == 3) {
                    estado.put(partes[1], partes[2]);
                } else if ("DEL".equals(partes[0]) && partes.length >= 2) {
                    estado.remove(partes[1]);
                }
            }
        }
    }

    public void put(String clave, String valor) throws IOException {
        validarToken(clave, true);
        validarToken(valor, false);
        appendLinea("SET|" + clave + "|" + valor);
        estado.put(clave, valor);
    }

    public void delete(String clave) throws IOException {
        validarToken(clave, true);
        appendLinea("DEL|" + clave);
        estado.remove(clave);
    }

    public Optional<String> get(String clave) {
        return Optional.ofNullable(estado.get(clave));
    }

    public int compactar() throws IOException {
        int lineasAntes = Files.exists(archivoLog) ? Files.readAllLines(archivoLog, StandardCharsets.UTF_8).size() : 0;
        List<String> nuevas = new ArrayList<>();
        for (Map.Entry<String, String> e : estado.entrySet()) {
            nuevas.add("SET|" + e.getKey() + "|" + e.getValue());
        }
        Path tmp = archivoLog.resolveSibling(archivoLog.getFileName() + ".tmp");
        Files.write(tmp, nuevas, StandardCharsets.UTF_8);
        Files.move(tmp, archivoLog, StandardCopyOption.REPLACE_EXISTING);
        return Math.max(0, lineasAntes - nuevas.size());
    }

    private void appendLinea(String linea) throws IOException {
        if (archivoLog.getParent() != null) Files.createDirectories(archivoLog.getParent());
        Files.writeString(archivoLog, linea + "\n", StandardCharsets.UTF_8, StandardOpenOption.CREATE, StandardOpenOption.APPEND);
    }

    private void validarToken(String s, boolean noBlanco) {
        if (s == null || (noBlanco && s.isBlank()) || s.contains("|") || s.contains("\n") || s.contains("\r")) {
            throw new IllegalArgumentException("Valor inválido para log");
        }
    }
}
