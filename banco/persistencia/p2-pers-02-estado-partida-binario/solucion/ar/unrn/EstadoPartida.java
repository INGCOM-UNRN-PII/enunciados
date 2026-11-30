package ar.unrn;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class EstadoPartida implements Serializable {
    private static final long serialVersionUID = 1L;

    private final String jugador;
    private final int nivel;
    private final int puntaje;
    private final List<String> inventario;

    public EstadoPartida(String jugador, int nivel, int puntaje, List<String> inventario) {
        if (jugador == null || jugador.isBlank()) {
            throw new IllegalArgumentException("El jugador es obligatorio");
        }
        if (nivel < 1 || puntaje < 0) {
            throw new IllegalArgumentException("Nivel o puntaje inválido");
        }
        if (inventario == null) {
            throw new IllegalArgumentException("El inventario no puede ser nulo");
        }
        this.jugador = jugador;
        this.nivel = nivel;
        this.puntaje = puntaje;
        this.inventario = new ArrayList<>(inventario);
    }

    public String getJugador() {
        return jugador;
    }

    public int getNivel() {
        return nivel;
    }

    public int getPuntaje() {
        return puntaje;
    }

    public List<String> getInventario() {
        return Collections.unmodifiableList(inventario);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof EstadoPartida that)) return false;
        return nivel == that.nivel && puntaje == that.puntaje
                && Objects.equals(jugador, that.jugador)
                && Objects.equals(inventario, that.inventario);
    }

    @Override
    public int hashCode() {
        return Objects.hash(jugador, nivel, puntaje, inventario);
    }
}
