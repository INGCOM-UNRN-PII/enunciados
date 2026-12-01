package ar.unrn;

import java.util.function.Supplier;

public class EjecutorConReintentos {
    private final EstrategiaReintento estrategia;
    private int intentosRealizados;
    private long esperaTotalSimuladaMs;

    public EjecutorConReintentos(EstrategiaReintento estrategia) {
        if (estrategia == null) {
            throw new IllegalArgumentException("La estrategia es obligatoria");
        }
        this.estrategia = estrategia;
    }

    public <T> T ejecutar(Supplier<T> operacion) {
        if (operacion == null) {
            throw new IllegalArgumentException("La operación no puede ser nula");
        }
        intentosRealizados = 0;
        esperaTotalSimuladaMs = 0;
        while (true) {
            intentosRealizados++;
            try {
                return operacion.get();
            } catch (RuntimeException ex) {
                if (!estrategia.debeReintentar(intentosRealizados)) {
                    throw ex;
                }
                esperaTotalSimuladaMs += estrategia.esperaMilisegundos(intentosRealizados);
            }
        }
    }

    public int intentosRealizados() {
        return intentosRealizados;
    }

    public long esperaTotalSimuladaMs() {
        return esperaTotalSimuladaMs;
    }
}
