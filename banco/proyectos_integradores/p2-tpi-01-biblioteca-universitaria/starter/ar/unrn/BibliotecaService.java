package ar.unrn;

import java.io.IOException;
import java.nio.file.Path;
import java.time.LocalDate;

public class BibliotecaService {

    public void registrarLibro(Libro libro) {
        throw new UnsupportedOperationException("Completar");
    }

    public Prestamo prestar(String isbn, String legajoSocio, LocalDate fecha, int diasPlazo) {
        throw new UnsupportedOperationException("Completar");
    }

    public double devolver(String isbn, String legajoSocio, LocalDate fechaDevolucion) {
        throw new UnsupportedOperationException("Completar");
    }

    public void exportarPrestamosActivosCsv(Path destino) throws IOException {
        throw new UnsupportedOperationException("Completar");
    }
}
