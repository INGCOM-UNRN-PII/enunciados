package ar.unrn;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

public class Subasta {
    private final String articulo;
    private double montoActual;
    private Oferta mejor;
    private final List<ObservadorSubasta> observadores = new ArrayList<>();

    public Subasta(String articulo, double precioBase) {
        if (articulo == null || articulo.isBlank() || precioBase < 0) {
            throw new IllegalArgumentException("Datos de subasta inválidos");
        }
        this.articulo = articulo;
        this.montoActual = precioBase;
    }

    public void suscribir(ObservadorSubasta obs) {
        Objects.requireNonNull(obs);
        if (!observadores.contains(obs)) {
            observadores.add(obs);
        }
    }

    public void desuscribir(ObservadorSubasta obs) {
        observadores.remove(obs);
    }

    public void ofertar(String postor, double monto) {
        if (postor == null || postor.isBlank() || monto <= montoActual) {
            throw new IllegalArgumentException("La oferta debe superar el monto actual");
        }
        montoActual = monto;
        mejor = new Oferta(postor, monto);
        for (ObservadorSubasta obs : List.copyOf(observadores)) {
            obs.actualizar(articulo, mejor);
        }
    }

    public Optional<Oferta> mejorOferta() {
        return Optional.ofNullable(mejor);
    }
}
