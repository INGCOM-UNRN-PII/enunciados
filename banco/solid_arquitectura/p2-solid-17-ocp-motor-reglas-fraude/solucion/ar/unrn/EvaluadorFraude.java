package ar.unrn;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class EvaluadorFraude {
    private final List<ReglaFraude> reglas;
    private final int umbralBloqueo;

    public EvaluadorFraude(List<ReglaFraude> reglas, int umbralBloqueo) {
        this.reglas = List.copyOf(Objects.requireNonNull(reglas));
        this.umbralBloqueo = umbralBloqueo;
    }

    public ResultadoFraude evaluar(Transaccion tx) {
        Objects.requireNonNull(tx);
        int total = 0;
        List<String> disparadas = new ArrayList<>();
        for (ReglaFraude regla : reglas) {
            int p = regla.puntajeRiesgo(tx);
            if (p > 0) {
                total += p;
                disparadas.add(regla.nombre());
            }
        }
        return new ResultadoFraude(total, total >= umbralBloqueo, List.copyOf(disparadas));
    }
}
