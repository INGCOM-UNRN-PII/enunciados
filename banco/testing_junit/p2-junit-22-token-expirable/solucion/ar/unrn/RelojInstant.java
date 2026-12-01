package ar.unrn;

import java.time.Instant;

@FunctionalInterface
public interface RelojInstant {
    Instant ahora();
}
