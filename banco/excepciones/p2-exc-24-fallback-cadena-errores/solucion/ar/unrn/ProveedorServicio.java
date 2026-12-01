package ar.unrn;

@FunctionalInterface
public interface ProveedorServicio {
    String ejecutar(String solicitud) throws EjecucionFallidaException;
}
