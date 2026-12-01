package ar.unrn;

public class SesionBloqueo implements AutoCloseable {
    private final String recurso;
    private final Runnable alCerrar;
    private boolean cerrada = false;

    SesionBloqueo(String recurso, Runnable alCerrar) {
        this.recurso = recurso;
        this.alCerrar = alCerrar;
    }

    public String operar(String comando) {
        if (cerrada) {
            throw new IllegalStateException("La sesión ya fue cerrada");
        }
        if (comando == null) {
            throw new IllegalArgumentException("El comando no puede ser nulo");
        }
        return recurso + ":" + comando;
    }

    public boolean estaCerrada() {
        return cerrada;
    }

    @Override
    public void close() {
        if (!cerrada) {
            cerrada = true;
            alCerrar.run();
        }
    }
}
