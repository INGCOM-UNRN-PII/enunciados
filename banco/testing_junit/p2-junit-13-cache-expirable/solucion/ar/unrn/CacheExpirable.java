package ar.unrn;

import java.time.Duration;
import java.time.Instant;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

public class CacheExpirable<K, V> {
    private record Entrada<V>(V valor, Instant expiraEn) {}

    private final Duration ttl;
    private final Reloj reloj;
    private final Map<K, Entrada<V>> datos = new HashMap<>();

    public CacheExpirable(Duration ttl, Reloj reloj) {
        Objects.requireNonNull(ttl);
        Objects.requireNonNull(reloj);
        if (ttl.isZero() || ttl.isNegative()) {
            throw new IllegalArgumentException("El TTL debe ser positivo");
        }
        this.ttl = ttl;
        this.reloj = reloj;
    }

    public void guardar(K clave, V valor) {
        Objects.requireNonNull(clave);
        Objects.requireNonNull(valor);
        datos.put(clave, new Entrada<>(valor, reloj.ahora().plus(ttl)));
    }

    public Optional<V> obtener(K clave) {
        Entrada<V> entrada = datos.get(clave);
        if (entrada == null) {
            return Optional.empty();
        }
        if (!reloj.ahora().isBefore(entrada.expiraEn())) {
            datos.remove(clave);
            return Optional.empty();
        }
        return Optional.of(entrada.valor());
    }
}
