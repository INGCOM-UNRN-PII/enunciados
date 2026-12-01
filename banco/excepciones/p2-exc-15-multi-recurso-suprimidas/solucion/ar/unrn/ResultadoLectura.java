package ar.unrn;

import java.util.List;

public class ResultadoLectura {
    private final String contenido;
    private final List<Throwable> suprimidas;

    public ResultadoLectura(String contenido, List<Throwable> suprimidas) {
        if (contenido == null || suprimidas == null) {
            throw new IllegalArgumentException("El contenido y las suprimidas no pueden ser nulos");
        }
        this.contenido = contenido;
        this.suprimidas = List.copyOf(suprimidas);
    }

    public String contenido() {
        return contenido;
    }

    public List<Throwable> suprimidas() {
        return suprimidas;
    }
}
