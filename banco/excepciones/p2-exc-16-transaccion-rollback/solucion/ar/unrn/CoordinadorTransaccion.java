package ar.unrn;

import java.util.ArrayList;
import java.util.List;

public class CoordinadorTransaccion {
    public void ejecutarTodo(List<PasoTransaccional> pasos) throws TransaccionException {
        if (pasos == null) {
            throw new IllegalArgumentException("La lista de pasos no puede ser nula");
        }
        for (PasoTransaccional p : pasos) {
            if (p == null) {
                throw new IllegalArgumentException("Ningún paso puede ser nulo");
            }
        }

        List<PasoTransaccional> ejecutados = new ArrayList<>();
        for (PasoTransaccional paso : pasos) {
            try {
                paso.ejecutar();
                ejecutados.add(paso);
            } catch (TransaccionException errorPrincipal) {
                for (int i = ejecutados.size() - 1; i >= 0; i--) {
                    try {
                        ejecutados.get(i).deshacer();
                    } catch (TransaccionException errRollback) {
                        errorPrincipal.addSuppressed(errRollback);
                    }
                }
                throw errorPrincipal;
            }
        }
    }
}
