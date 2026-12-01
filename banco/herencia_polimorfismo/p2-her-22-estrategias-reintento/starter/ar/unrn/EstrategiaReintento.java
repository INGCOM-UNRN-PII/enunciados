package ar.unrn;

public interface EstrategiaReintento {
    boolean debeReintentar(int intentoFallido);
    long esperaMilisegundos(int intentoFallido);
}
