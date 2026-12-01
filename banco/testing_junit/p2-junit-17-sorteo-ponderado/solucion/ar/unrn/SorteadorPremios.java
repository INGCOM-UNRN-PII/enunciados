package ar.unrn;

import java.util.List;

public class SorteadorPremios {
    private final FuenteAleatoria fuente;

    public SorteadorPremios(FuenteAleatoria fuente) {
        if (fuente == null) {
            throw new IllegalArgumentException("La fuente aleatoria no puede ser nula");
        }
        this.fuente = fuente;
    }

    public String sortear(List<Participante> participantes) {
        if (participantes == null || participantes.isEmpty()) {
            throw new IllegalStateException("No hay participantes para sortear");
        }
        int total = 0;
        for (Participante p : participantes) {
            total += p.boletos();
        }
        double r = fuente.siguienteFraccion();
        if (r < 0.0 || r >= 1.0) {
            throw new IllegalStateException("Valor aleatorio fuera de rango [0, 1): " + r);
        }
        int objetivo = (int) (r * total);
        int acumulado = 0;
        for (Participante p : participantes) {
            acumulado += p.boletos();
            if (acumulado > objetivo) {
                return p.nombre();
            }
        }
        throw new IllegalStateException("No se pudo seleccionar ganador");
    }
}
