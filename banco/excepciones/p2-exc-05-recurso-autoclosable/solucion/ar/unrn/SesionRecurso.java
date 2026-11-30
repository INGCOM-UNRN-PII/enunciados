package ar.unrn;

public class SesionRecurso implements AutoCloseable {
    private boolean cerrada = false;

    public String ejecutar(String comando) {
        if (cerrada) {
            throw new IllegalStateException("La sesión ya fue cerrada");
        }
        if ("FALLAR".equals(comando)) {
            throw new RuntimeException("Fallo simulado");
        }
        return "OK:" + comando;
    }

    @Override
    public void close() {
        cerrada = true;
    }

    public boolean estaCerrada() {
        return cerrada;
    }
}
