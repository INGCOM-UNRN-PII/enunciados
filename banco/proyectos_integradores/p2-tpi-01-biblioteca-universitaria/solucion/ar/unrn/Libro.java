package ar.unrn;

public record Libro(String isbn, String titulo, int copiasTotales) {
    public Libro {
        if (isbn == null || isbn.isBlank() || titulo == null || titulo.isBlank() || copiasTotales <= 0) {
            throw new IllegalArgumentException("Datos de libro inválidos");
        }
    }
}
