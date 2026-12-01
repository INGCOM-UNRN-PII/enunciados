package ar.unrn;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class BibliotecaService {
    private static final double MULTA_DIARIA = 500.0;

    private final Map<String, Integer> stockDisponible = new HashMap<>();
    private final List<Prestamo> activos = new ArrayList<>();

    public void registrarLibro(Libro libro) {
        if (libro == null) {
            throw new IllegalArgumentException("Libro nulo");
        }
        stockDisponible.merge(libro.isbn(), libro.copiasTotales(), Integer::sum);
    }

    public Prestamo prestar(String isbn, String legajoSocio, LocalDate fecha, int diasPlazo) {
        if (isbn == null || legajoSocio == null || legajoSocio.isBlank() || fecha == null || diasPlazo <= 0) {
            throw new IllegalArgumentException("Parámetros inválidos");
        }
        int disponibles = stockDisponible.getOrDefault(isbn, 0);
        if (disponibles <= 0) {
            throw new BibliotecaException("Sin stock disponible para ISBN: " + isbn);
        }
        boolean yaPrestado = activos.stream()
                .anyMatch(p -> p.isbn().equals(isbn) && p.legajoSocio().equals(legajoSocio));
        if (yaPrestado) {
            throw new BibliotecaException("El socio ya posee un préstamo activo de ese libro");
        }
        stockDisponible.put(isbn, disponibles - 1);
        Prestamo p = new Prestamo(isbn, legajoSocio, fecha, fecha.plusDays(diasPlazo));
        activos.add(p);
        return p;
    }

    public double devolver(String isbn, String legajoSocio, LocalDate fechaDevolucion) {
        if (isbn == null || legajoSocio == null || fechaDevolucion == null) {
            throw new IllegalArgumentException("Parámetros inválidos");
        }
        Prestamo encontrado = null;
        for (Prestamo p : activos) {
            if (p.isbn().equals(isbn) && p.legajoSocio().equals(legajoSocio)) {
                encontrado = p;
                break;
            }
        }
        if (encontrado == null) {
            throw new BibliotecaException("No existe préstamo activo");
        }
        activos.remove(encontrado);
        stockDisponible.merge(isbn, 1, Integer::sum);
        if (encontrado.estaVencido(fechaDevolucion)) {
            long dias = ChronoUnit.DAYS.between(encontrado.fechaVencimiento(), fechaDevolucion);
            return dias * MULTA_DIARIA;
        }
        return 0.0;
    }

    public void exportarPrestamosActivosCsv(Path destino) throws IOException {
        if (destino == null) {
            throw new IllegalArgumentException("Destino nulo");
        }
        List<String> lineas = new ArrayList<>();
        lineas.add("isbn,legajo,fechaPrestamo,fechaVencimiento");
        for (Prestamo p : activos) {
            lineas.add(String.join(",", p.isbn(), p.legajoSocio(),
                    p.fechaPrestamo().toString(), p.fechaVencimiento().toString()));
        }
        Files.write(destino, lineas);
    }
}
