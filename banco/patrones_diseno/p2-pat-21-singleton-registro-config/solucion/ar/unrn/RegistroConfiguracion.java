package ar.unrn;

import java.util.Objects;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

public final class RegistroConfiguracion {
    private final ConcurrentMap<String, String> propiedades = new ConcurrentHashMap<>();

    private RegistroConfiguracion() {}

    private static final class Holder {
        private static final RegistroConfiguracion INSTANCIA = new RegistroConfiguracion();
    }

    public static RegistroConfiguracion instancia() {
        return Holder.INSTANCIA;
    }

    public void definir(String clave, String valor) {
        if (clave == null || clave.isBlank()) throw new IllegalArgumentException("Clave inválida");
        propiedades.put(clave, Objects.requireNonNull(valor));
    }

    public Optional<String> obtener(String clave) {
        return Optional.ofNullable(propiedades.get(clave));
    }

    public void limpiar() {
        propiedades.clear();
    }
}
