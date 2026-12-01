package ar.unrn;

public class ReglaBonusRacha implements ReglaPuntuacion {
    private final int puntosPorRacha;

    public ReglaBonusRacha(int puntosPorRacha) {
        if (puntosPorRacha < 0) {
            throw new IllegalArgumentException("Los puntos por racha no pueden ser negativos");
        }
        this.puntosPorRacha = puntosPorRacha;
    }

    @Override
    public int calcularPuntos(EventoJuego evento) {
        return evento.rachaActual() * puntosPorRacha;
    }
}
