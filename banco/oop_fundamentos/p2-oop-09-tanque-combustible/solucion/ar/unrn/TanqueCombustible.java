package ar.unrn;

public class TanqueCombustible {
    private final double capacidadLitros;
    private final double consumoCada100Km;
    private double nivelActual;

    public TanqueCombustible(double capacidadLitros, double consumoLitrosCada100Km) {
        if (capacidadLitros <= 0 || consumoLitrosCada100Km <= 0) {
            throw new IllegalArgumentException("Capacidad y consumo deben ser positivos");
        }
        this.capacidadLitros = capacidadLitros;
        this.consumoCada100Km = consumoLitrosCada100Km;
        this.nivelActual = 0.0;
    }

    public double cargar(double litros) {
        if (litros <= 0) {
            throw new IllegalArgumentException("Los litros a cargar deben ser positivos");
        }
        double espacio = capacidadLitros - nivelActual;
        if (litros > espacio) {
            nivelActual = capacidadLitros;
            return litros - espacio;
        }
        nivelActual += litros;
        return 0.0;
    }

    public void recorrer(double kilometros) {
        if (kilometros <= 0) {
            throw new IllegalArgumentException("Los kilómetros deben ser positivos");
        }
        double necesario = (kilometros / 100.0) * consumoCada100Km;
        if (necesario > nivelActual) {
            throw new IllegalStateException("Combustible insuficiente para el recorrido");
        }
        nivelActual -= necesario;
    }

    public double nivelActual() {
        return nivelActual;
    }

    public double autonomiaRestanteKm() {
        return (nivelActual / consumoCada100Km) * 100.0;
    }

    public double porcentajeLlenado() {
        return (nivelActual / capacidadLitros) * 100.0;
    }
}
