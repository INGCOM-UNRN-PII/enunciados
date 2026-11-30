package ar.unrn;

import java.util.List;

public class ReporteVentas {
    private final String titulo;
    private final List<FilaReporte> filas;

    public ReporteVentas(String titulo, List<FilaReporte> filas) {
        if (titulo == null || titulo.isBlank()) {
            throw new IllegalArgumentException("Título obligatorio");
        }
        if (filas == null) {
            throw new IllegalArgumentException("Filas no puede ser nulo");
        }
        this.titulo = titulo;
        this.filas = List.copyOf(filas);
    }

    public String titulo() { return titulo; }
    public List<FilaReporte> filas() { return filas; }
    public double total() { return filas.stream().mapToDouble(FilaReporte::monto).sum(); }
}
