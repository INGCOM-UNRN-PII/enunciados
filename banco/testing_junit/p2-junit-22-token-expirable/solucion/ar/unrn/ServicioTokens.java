package ar.unrn;

import java.time.Duration;
import java.time.Instant;
import java.util.HashMap;
import java.util.Map;

public class ServicioTokens {
    private final RelojInstant reloj;
    private final GeneradorCodigo generador;
    private final Duration ttl;
    private final Map<String, Instant> tokens = new HashMap<>();

    public ServicioTokens(RelojInstant reloj, GeneradorCodigo generador, Duration ttl) {
        if (reloj == null || generador == null || ttl == null || ttl.isZero() || ttl.isNegative()) {
            throw new IllegalArgumentException("Parámetros inválidos");
        }
        this.reloj = reloj;
        this.generador = generador;
        this.ttl = ttl;
    }

    public String emitir(String usuario) {
        if (usuario == null || usuario.isBlank()) {
            throw new IllegalArgumentException("El usuario es obligatorio");
        }
        String codigo = generador.generar();
        tokens.put(codigo, reloj.ahora().plus(ttl));
        return codigo;
    }

    public boolean esValido(String codigo) {
        if (codigo == null) {
            return false;
        }
        Instant expira = tokens.get(codigo);
        return expira != null && reloj.ahora().isBefore(expira);
    }

    public void revocar(String codigo) {
        if (codigo != null) {
            tokens.remove(codigo);
        }
    }
}
