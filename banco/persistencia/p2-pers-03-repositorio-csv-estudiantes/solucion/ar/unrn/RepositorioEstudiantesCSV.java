package ar.unrn;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Optional;

public class RepositorioEstudiantesCSV {
    private static final String HEADER = "legajo,nombre,promedio";

    public void guardarTodos(Path archivo, List<Estudiante> estudiantes) {
        if (archivo == null || estudiantes == null) {
            throw new IllegalArgumentException("Archivo y lista son obligatorios");
        }
        List<String> lineas = new ArrayList<>(estudiantes.size() + 1);
        lineas.add(HEADER);
        for (Estudiante e : estudiantes) {
            lineas.add(String.format(Locale.US, "%s,%s,%.2f", e.legajo(), e.nombre(), e.promedio()));
        }
        try {
            if (archivo.getParent() != null) {
                Files.createDirectories(archivo.getParent());
            }
            Files.write(archivo, lineas, StandardCharsets.UTF_8);
        } catch (IOException ex) {
            throw new PersistenciaException("Error al escribir CSV", ex);
        }
    }

    public List<Estudiante> cargarTodos(Path archivo) {
        if (archivo == null) {
            throw new IllegalArgumentException("El archivo no puede ser nulo");
        }
        if (Files.notExists(archivo)) {
            return List.of();
        }
        try {
            List<String> lineas = Files.readAllLines(archivo, StandardCharsets.UTF_8);
            if (lineas.isEmpty()) {
                return List.of();
            }
            if (!HEADER.equals(lineas.get(0).trim())) {
                throw new PersistenciaException("Encabezado CSV inválido");
            }
            List<Estudiante> resultado = new ArrayList<>();
            for (int i = 1; i < lineas.size(); i++) {
                String linea = lineas.get(i).trim();
                if (linea.isEmpty()) {
                    continue;
                }
                String[] partes = linea.split(",");
                if (partes.length != 3) {
                    throw new PersistenciaException("Línea malformada en fila " + (i + 1));
                }
                try {
                    double prom = Double.parseDouble(partes[2].trim());
                    resultado.add(new Estudiante(partes[0].trim(), partes[1].trim(), prom));
                } catch (RuntimeException ex) {
                    throw new PersistenciaException("Datos inválidos en fila " + (i + 1), ex);
                }
            }
            return resultado;
        } catch (IOException ex) {
            throw new PersistenciaException("Error al leer CSV", ex);
        }
    }

    public Optional<Estudiante> buscarPorLegajo(Path archivo, String legajo) {
        if (legajo == null || legajo.isBlank()) {
            return Optional.empty();
        }
        return cargarTodos(archivo).stream()
                .filter(e -> e.legajo().equals(legajo))
                .findFirst();
    }
}
