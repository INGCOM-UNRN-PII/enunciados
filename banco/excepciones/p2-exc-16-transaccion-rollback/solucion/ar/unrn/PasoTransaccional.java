package ar.unrn;

public interface PasoTransaccional {
    void ejecutar() throws TransaccionException;

    void deshacer() throws TransaccionException;
}
