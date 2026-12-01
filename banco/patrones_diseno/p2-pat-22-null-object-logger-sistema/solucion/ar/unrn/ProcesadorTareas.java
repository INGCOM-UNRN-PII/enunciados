package ar.unrn;

import java.util.List;

public class ProcesadorTareas {
    private final LoggerSistema logger;

    public ProcesadorTareas(LoggerSistema logger) {
        this.logger = logger != null ? logger : new LoggerNulo();
    }

    public int ejecutarLote(List<String> tareas) {
        int ok = 0;
        for (String t : tareas) {
            if (t == null || t.isBlank()) {
                logger.error("INVALIDA");
            } else {
                logger.info("OK:" + t);
                ok++;
            }
        }
        return ok;
    }
}
