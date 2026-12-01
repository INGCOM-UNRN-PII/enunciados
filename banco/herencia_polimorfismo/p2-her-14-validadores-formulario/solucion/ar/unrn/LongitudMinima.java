package ar.unrn;

public class LongitudMinima implements Validador<String> {
    private final int minimo;

    public LongitudMinima(int minimo) {
        if (minimo < 1) {
            throw new IllegalArgumentException("El mínimo debe ser >= 1");
        }
        this.minimo = minimo;
    }

    @Override
    public boolean esValido(String valor) {
        return valor != null && valor.length() >= minimo;
    }

    @Override
    public String mensajeError() {
        return "Longitud mínima requerida: " + minimo;
    }
}
