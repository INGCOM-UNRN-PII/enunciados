package ar.unrn;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class PlanificadorFlota {
    public Optional<Transporte> elegirMasEconomico(List<Transporte> flota, double km) {
        if (flota == null || km < 0) throw new IllegalArgumentException("Parámetros inválidos");
        return flota.stream()
                .filter(t -> t.autonomiaKm() >= km)
                .min(Comparator.comparingDouble(t -> t.costoViaje(km)));
    }
}
