package ar.unrn;

public interface TorreControl {
    void registrar(Aeronave aeronave);
    boolean solicitarAterrizaje(Aeronave aeronave);
    void liberarPista(Aeronave aeronave);
}
