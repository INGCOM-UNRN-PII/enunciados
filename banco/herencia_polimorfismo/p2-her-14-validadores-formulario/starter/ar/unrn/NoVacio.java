package ar.unrn;

public class NoVacio implements Validador<String> {
    @Override
    public boolean esValido(String valor) {
        throw new UnsupportedOperationException("Completar");
    }

    @Override
    public String mensajeError() {
        throw new UnsupportedOperationException("Completar");
    }
}
