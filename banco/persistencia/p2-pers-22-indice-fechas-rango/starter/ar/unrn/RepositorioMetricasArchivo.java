package ar.unrn;

import java.io.IOException;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.List;

public class RepositorioMetricasArchivo {
    public RepositorioMetricasArchivo(Path archivo) { throw new UnsupportedOperationException("Completar"); }
    public void guardar(MetricaDiaria metrica) throws IOException { throw new UnsupportedOperationException("Completar"); }
    public List<MetricaDiaria> buscarEntre(LocalDate desdeInclusive, LocalDate hastaInclusive) throws IOException { throw new UnsupportedOperationException("Completar"); }
}
