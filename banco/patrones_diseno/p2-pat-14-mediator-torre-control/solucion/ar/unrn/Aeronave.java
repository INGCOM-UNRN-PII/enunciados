package ar.unrn;

import java.util.Objects;

public class Aeronave {
    private final String matricula;
    private final TorreControl torre;
    private boolean enTierra = false;

    public Aeronave(String matricula, TorreControl torre) {
        if (matricula == null || matricula.isBlank()) throw new IllegalArgumentException("Matrícula inválida");
        this.matricula = matricula;
        this.torre = Objects.requireNonNull(torre);
        this.torre.registrar(this);
    }

    public String matricula() { return matricula; }
    public boolean enTierra() { return enTierra; }

    public boolean pedirAterrizaje() {
        if (enTierra) return false;
        boolean autorizado = torre.solicitarAterrizaje(this);
        if (autorizado) enTierra = true;
        return autorizado;
    }

    public void despegar() {
        if (!enTierra) throw new IllegalStateException("La aeronave ya está en vuelo");
        torre.liberarPista(this);
        enTierra = false;
    }
}
