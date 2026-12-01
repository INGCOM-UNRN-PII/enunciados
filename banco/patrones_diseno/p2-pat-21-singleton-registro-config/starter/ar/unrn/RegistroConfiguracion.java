package ar.unrn;

import java.util.Optional;

public final class RegistroConfiguracion {
    private RegistroConfiguracion() {}

    public static RegistroConfiguracion instancia() {
        throw new UnsupportedOperationException("Completar");
    }

    public void definir(String clave, String valor) { throw new UnsupportedOperationException("Completar"); }
    public Optional<String> obtener(String clave) { throw new UnsupportedOperationException("Completar"); }
    public void limpiar() { throw new UnsupportedOperationException("Completar"); }
}
