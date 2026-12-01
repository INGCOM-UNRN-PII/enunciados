package ar.unrn;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;

public class RepositorioMetricasArchivo {
    private final Path archivo;

    public RepositorioMetricasArchivo(Path archivo) {
        this.archivo = Objects.requireNonNull(archivo);
    }

    public void guardar(MetricaDiaria m) throws IOException {
        Objects.requireNonNull(m);
        if (m.fecha() == null || m.nombre() == null || m.nombre().isBlank() || m.nombre().contains(";")) {
            throw new IllegalArgumentException("Métrica inválida");
        }
        if (archivo.getParent() != null) Files.createDirectories(archivo.getParent());
        String linea = m.fecha() + ";" + m.nombre() + ";" + m.valor() + "\n";
        Files.writeString(archivo, linea, StandardCharsets.UTF_8, StandardOpenOption.CREATE, StandardOpenOption.APPEND);
    }

    public List<MetricaDiaria> buscarEntre(LocalDate desdeInclusive, LocalDate hastaInclusive) throws IOException {
        Objects.requireNonNull(desdeInclusive);
        Objects.requireNonNull(hastaInclusive);
        if (desdeInclusive.isAfter(hastaInclusive)) {
            throw new IllegalArgumentException("Rango de fechas inválido");
        }
        if (!Files.exists(archivo)) return List.of();
        List<MetricaDiaria> res = new ArrayList<>();
        for (String linea : Files.readAllLines(archivo, StandardCharsets.UTF_8)) {
            if (linea.isBlank()) continue;
            String[] p = linea.split(";", 3);
            LocalDate f = LocalDate.parse(p[0]);
            if (!f.isBefore(desdeInclusive) && !f.isAfter(hastaInclusive)) {
                res.add(new MetricaDiaria(f, p[1], Double.parseDouble(p[2])));
            }
        }
        res.sort(Comparator.comparing(MetricaDiaria::fecha));
        return res;
    }
}
