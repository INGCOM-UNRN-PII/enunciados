package ar.unrn;

import java.util.List;

public class GestorSuscripciones {
    public double sumarCostoAnual(List<PlanSuscripcion> planes) {
        return planes.stream().mapToDouble(PlanSuscripcion::calcularCostoAnual).sum();
    }

    public List<PlanSuscripcion> filtrarCompatibles(List<PlanSuscripcion> planes, int pantallasRequeridas) {
        return planes.stream()
                .filter(p -> p.permiteReproduccionSimultanea(pantallasRequeridas))
                .toList();
    }
}
