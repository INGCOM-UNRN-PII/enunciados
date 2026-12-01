package ar.unrn;

import java.time.Duration;

public class ServicioTokens {
    public ServicioTokens(RelojInstant reloj, GeneradorCodigo generador, Duration ttl) {
        throw new UnsupportedOperationException("Completar");
    }

    public String emitir(String usuario) {
        throw new UnsupportedOperationException("Completar");
    }

    public boolean esValido(String codigo) {
        throw new UnsupportedOperationException("Completar");
    }

    public void revocar(String codigo) {
        throw new UnsupportedOperationException("Completar");
    }
}
