package ar.unrn;

public class Participante {
    private final String nombre;
    private final int boletos;

    public Participante(String nombre, int boletos) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre es obligatorio");
        }
        if (boletos <= 0) {
            throw new IllegalArgumentException("Los boletos deben ser positivos");
        }
        this.nombre = nombre;
        this.boletos = boletos;
    }

    public String nombre() {
        return nombre;
    }

    public int boletos() {
        return boletos;
    }
}
