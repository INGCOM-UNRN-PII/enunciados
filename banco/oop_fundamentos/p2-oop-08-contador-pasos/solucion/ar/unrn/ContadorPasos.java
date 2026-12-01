package ar.unrn;

public class ContadorPasos {
    private final int metaDiaria;
    private final double longitudPasoMetros;
    private int pasosHoy;
    private int rachaDias;

    public ContadorPasos(int metaDiaria, double longitudPasoMetros) {
        if (metaDiaria <= 0 || longitudPasoMetros <= 0) {
            throw new IllegalArgumentException("La meta y longitud de paso deben ser positivas");
        }
        this.metaDiaria = metaDiaria;
        this.longitudPasoMetros = longitudPasoMetros;
    }

    public void registrarPasos(int pasos) {
        if (pasos <= 0) {
            throw new IllegalArgumentException("Los pasos deben ser positivos");
        }
        this.pasosHoy += pasos;
    }

    public double distanciaRecorridaMetros() {
        return pasosHoy * longitudPasoMetros;
    }

    public boolean cumplioMeta() {
        return pasosHoy >= metaDiaria;
    }

    public void cerrarDia() {
        if (cumplioMeta()) {
            rachaDias++;
        } else {
            rachaDias = 0;
        }
        pasosHoy = 0;
    }

    public int pasosHoy() {
        return pasosHoy;
    }

    public int rachaDias() {
        return rachaDias;
    }

    public int metaDiaria() {
        return metaDiaria;
    }
}
