package ar.unrn;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class CsvCodec {
    public String formatearFila(List<String> campos) {
        if (campos == null) {
            throw new IllegalArgumentException("Los campos no pueden ser nulos");
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < campos.size(); i++) {
            if (i > 0) sb.append(',');
            String campo = campos.get(i) == null ? "" : campos.get(i);
            if (campo.contains(",") || campo.contains("\"")) {
                sb.append('"').append(campo.replace("\"", "\"\"")).append('"');
            } else {
                sb.append(campo);
            }
        }
        return sb.toString();
    }

    public List<String> parsearFila(String linea) {
        if (linea == null) {
            throw new IllegalArgumentException("La línea no puede ser nula");
        }
        List<String> campos = new ArrayList<>();
        StringBuilder actual = new StringBuilder();
        boolean enComillas = false;
        boolean inicioCampo = true;

        for (int i = 0; i < linea.length(); i++) {
            char c = linea.charAt(i);
            if (enComillas) {
                if (c == '"') {
                    if (i + 1 < linea.length() && linea.charAt(i + 1) == '"') {
                        actual.append('"');
                        i++;
                    } else {
                        enComillas = false;
                    }
                } else {
                    actual.append(c);
                }
            } else {
                if (c == ',' ) {
                    campos.add(actual.toString());
                    actual.setLength(0);
                    inicioCampo = true;
                } else if (c == '"' && inicioCampo) {
                    enComillas = true;
                    inicioCampo = false;
                } else if (c == '"') {
                    throw new IllegalArgumentException("Comilla inesperada en medio de campo sin comillas");
                } else {
                    actual.append(c);
                    inicioCampo = false;
                }
            }
        }
        if (enComillas) {
            throw new IllegalArgumentException("Comilla sin cerrar en fila CSV");
        }
        campos.add(actual.toString());
        return campos;
    }

    public void escribirTabla(Path archivo, List<List<String>> filas) {
        if (archivo == null || filas == null) {
            throw new IllegalArgumentException("Archivo y filas son obligatorios");
        }
        List<String> lineas = new ArrayList<>(filas.size());
        for (List<String> fila : filas) {
            lineas.add(formatearFila(fila));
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

    public List<List<String>> leerTabla(Path archivo) {
        if (archivo == null) {
            throw new IllegalArgumentException("Archivo nulo");
        }
        if (Files.notExists(archivo)) {
            return List.of();
        }
        try {
            List<String> lineas = Files.readAllLines(archivo, StandardCharsets.UTF_8);
            List<List<String>> tabla = new ArrayList<>();
            for (String linea : lineas) {
                if (!linea.isEmpty()) {
                    tabla.add(parsearFila(linea));
                }
            }
            return tabla;
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }
}
