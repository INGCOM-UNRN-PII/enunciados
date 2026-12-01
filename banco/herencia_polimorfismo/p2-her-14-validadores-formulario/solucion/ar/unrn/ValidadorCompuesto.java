package ar.unrn;

import java.util.ArrayList;
import java.util.List;

public class ValidadorCompuesto<T> {
    private final List<Validador<T>> reglas;

    public ValidadorCompuesto(List<Validador<T>> reglas) {
        if (reglas == null) {
            throw new IllegalArgumentException("La lista de reglas no puede ser nula");
        }
        for (Validador<T> r : reglas) {
            if (r == null) {
                throw new IllegalArgumentException("Ninguna regla puede ser nula");
            }
        }
        this.reglas = List.copyOf(reglas);
    }

    public List<String> validar(T valor) {
        List<String> errores = new ArrayList<>();
        for (Validador<T> r : reglas) {
            if (!r.esValido(valor)) {
                errores.add(r.mensajeError());
            }
        }
        return errores;
    }

    public boolean esValido(T valor) {
        return validar(valor).isEmpty();
    }
}
