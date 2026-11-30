package ar.unrn;

public class Semaforo {
    private EstadoSemaforo estado = EstadoSemaforo.ROJO;

    public void avanzar() {
        switch (estado) {
            case ROJO -> estado = EstadoSemaforo.VERDE;
            case VERDE -> estado = EstadoSemaforo.AMARILLO;
            case AMARILLO -> estado = EstadoSemaforo.ROJO;
            case INTERMITENTE -> throw new IllegalStateException("No se puede avanzar en modo intermitente");
        }
    }

    public void ponerIntermitente() {
        if (estado == EstadoSemaforo.INTERMITENTE) {
            throw new IllegalStateException("El semáforo ya está intermitente");
        }
        estado = EstadoSemaforo.INTERMITENTE;
    }

    public void restaurar() {
        if (estado != EstadoSemaforo.INTERMITENTE) {
            throw new IllegalStateException("Solo se puede restaurar desde modo intermitente");
        }
        estado = EstadoSemaforo.ROJO;
    }

    public boolean puedeCircular() {
        return estado == EstadoSemaforo.VERDE;
    }

    public EstadoSemaforo estadoActual() {
        return estado;
    }
}
