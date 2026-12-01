package ar.unrn;

public class CircuitBreaker {
    private final int umbralFallos;
    private int fallosConsecutivos;

    public CircuitBreaker(int umbralFallos) {
        if (umbralFallos < 1) {
            throw new IllegalArgumentException("El umbral debe ser al menos 1");
        }
        this.umbralFallos = umbralFallos;
        this.fallosConsecutivos = 0;
    }

    public <T> T ejecutar(OperacionRemota<T> operacion) throws Exception {
        if (operacion == null) {
            throw new IllegalArgumentException("La operación no puede ser nula");
        }
        if (estaAbierto()) {
            throw new CircuitoAbiertoException("Circuito abierto tras " + fallosConsecutivos + " fallos");
        }
        try {
            T resultado = operacion.ejecutar();
            fallosConsecutivos = 0;
            return resultado;
        } catch (Exception e) {
            fallosConsecutivos++;
            throw e;
        }
    }

    public void resetear() {
        fallosConsecutivos = 0;
    }

    public boolean estaAbierto() {
        return fallosConsecutivos >= umbralFallos;
    }

    public int fallosConsecutivos() {
        return fallosConsecutivos;
    }
}
