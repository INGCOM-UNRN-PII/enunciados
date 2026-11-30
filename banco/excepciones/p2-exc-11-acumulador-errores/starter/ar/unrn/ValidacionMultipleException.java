package ar.unrn;

import java.util.List;

public class ValidacionMultipleException extends Exception {
    private final List<String> errores;

    public ValidacionMultipleException(List<String> errores) {
        super("Errores de validación: " + errores);
        this.errores = List.copyOf(errores);
    }

    public List<String> errores() {
        return errores;
    }
}
