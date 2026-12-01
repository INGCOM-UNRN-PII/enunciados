package ar.unrn;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Optional;
import java.util.function.LongSupplier;

public class CacheExpirable<K, V> {
    private record Entrada<V>(V valor, long expiraEn) {}

    private final LongSupplier relojMillis;
    private final Map<K, Entrada<V>> datos = new HashMap<>();

    public CacheExpirable(LongSupplier relojMillis) {
        if (relojMillis == null) {
            throw new IllegalArgumentException("El reloj es obligatorio");
        }
        this.relojMillis = relojMillis;
    }

    public void put(K clave, V valor, long ttlMillis) {
        if (clave == null || valor == null || ttlMillis <= 0) {
            throw new IllegalArgumentException("Clave, valor no nulos y TTL > 0");
        }
        long expiraEn = relojMillis.getAsLong() + ttlMillis;
        datos.put(clave, new Entrada<>(valor, expiraEn));
    }

    public Optional<V> get(K clave) {
        if (clave == null) {
            throw new IllegalArgumentException("La clave no puede ser nula");
        }
        Entrada<V> entrada = datos.get(clave);
        if (entrada == null) {
            return Optional.empty();
        }
        if (relojMillis.getAsLong() >= entrada.expiraEn()) {
            datos.remove(clave);
            return Optional.empty();
        }
        return Optional.of(entrada.valor());
    }

    public int limpiarExpirados() {
        long ahora = relojMillis.getAsLong();
        int eliminados = 0;
        Iterator<Map.Entry<K, Entrada<V>>> it = datos.entrySet().iterator();
        while (it.hasNext()) {
            if (ahora >= it.next().getValue().expiraEn()) {
                it.remove();
                eliminados++;
            }
        }
        return eliminados;
    }

    public int size() {
        limpiarExpirados();
        return datos.size();
    }
}
