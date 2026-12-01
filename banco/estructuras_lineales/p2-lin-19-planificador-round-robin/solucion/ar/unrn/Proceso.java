package ar.unrn;

public class Proceso {
    private final String id;
    private int tiempoRestante;

    public Proceso(String id, int tiempoRestante) {
        if (id == null || id.isBlank() || tiempoRestante <= 0) {
            throw new IllegalArgumentException("Datos de proceso inválidos");
        }
        this.id = id;
        this.tiempoRestante = tiempoRestante;
    }

    public String id() {
        return id;
    }

    public int tiempoRestante() {
        return tiempoRestante;
    }

    void consumir(int unidades) {
        this.tiempoRestante = Math.max(0, this.tiempoRestante - unidades);
    }
}
