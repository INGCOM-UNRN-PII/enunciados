package ar.unrn;

public record Paquete(double pesoKg, double distanciaKm, double valorDeclarado) {
    public Paquete {
        if (pesoKg <= 0 || distanciaKm < 0 || valorDeclarado < 0) {
            throw new IllegalArgumentException("Datos de paquete inválidos");
        }
    }
}
