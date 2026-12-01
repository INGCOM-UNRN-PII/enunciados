package ar.unrn;

import java.util.HashSet;
import java.util.Set;

public class GestorBloqueos {
    private final Set<String> bloqueados = new HashSet<>();

    public boolean estaBloqueado(String recurso) {
        return recurso != null && bloqueados.contains(recurso);
    }

    public SesionBloqueo adquirir(String recurso) {
        if (recurso == null || recurso.isBlank()) {
            throw new IllegalArgumentException("El nombre del recurso es obligatorio");
        }
        if (bloqueados.contains(recurso)) {
            throw new IllegalStateException("El recurso ya está bloqueado: " + recurso);
        }
        bloqueados.add(recurso);
        return new SesionBloqueo(recurso, () -> bloqueados.remove(recurso));
    }
}
