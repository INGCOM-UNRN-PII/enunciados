package ar.unrn;

import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.Objects;

public class GestorVencimientos {
    private final Reloj reloj;

    public GestorVencimientos(Reloj reloj) {
        this.reloj = Objects.requireNonNull(reloj);
    }

    public boolean estaVencida(Cuota cuota) {
        Objects.requireNonNull(cuota);
        return reloj.hoy().isAfter(cuota.fechaVencimiento());
    }

    public double calcularMontoConRecargo(Cuota cuota, double tasaDiaria) {
        if (tasaDiaria < 0) throw new IllegalArgumentException("Tasa negativa");
        if (!estaVencida(cuota)) {
            return cuota.monto();
        }
        long dias = ChronoUnit.DAYS.between(cuota.fechaVencimiento(), reloj.hoy());
        return cuota.monto() + (cuota.monto() * tasaDiaria * dias);
    }

    public List<Cuota> filtrarVencidas(List<Cuota> cuotas) {
        if (cuotas == null) throw new IllegalArgumentException("Lista nula");
        return cuotas.stream().filter(this::estaVencida).toList();
    }
}
