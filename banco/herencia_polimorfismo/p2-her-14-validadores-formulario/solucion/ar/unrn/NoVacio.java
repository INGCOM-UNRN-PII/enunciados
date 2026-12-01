package ar.unrn;

public class NoVacio implements Validador<String> {
    @Override
    public boolean esValido(String valor) {
        return valor != null && !valor.isBlank();
    }

    @Override
    public String mensajeError() {
        return "El campo no puede estar vacío";
    }
}
