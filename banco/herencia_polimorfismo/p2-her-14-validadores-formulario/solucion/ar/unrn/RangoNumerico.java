package ar.unrn;

public class RangoNumerico implements Validador<Integer> {
    private final int min;
    private final int max;

    public RangoNumerico(int min, int max) {
        if (min > max) {
            throw new IllegalArgumentException("El mínimo no puede superar al máximo");
        }
        this.min = min;
        this.max = max;
    }

    @Override
    public boolean esValido(Integer valor) {
        return valor != null && valor >= min && valor <= max;
    }

    @Override
    public String mensajeError() {
        return "El valor debe estar entre " + min + " y " + max;
    }
}
