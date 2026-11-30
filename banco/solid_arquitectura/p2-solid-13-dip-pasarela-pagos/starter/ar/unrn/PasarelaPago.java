package ar.unrn;
public interface PasarelaPago {
    ResultadoCobro cobrar(String tarjeta, double monto);
}
