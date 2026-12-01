package ar.unrn;

public class ReglaBonusJefe implements ReglaPuntuacion {
    private final int multiplicador;

    public ReglaBonusJefe(int multiplicador) {
        if (multiplicador < 1) {
            throw new IllegalArgumentException("El multiplicador debe ser >= 1");
        }
        this.multiplicador = multiplicador;
    }

    @Override
    public int calcularPuntos(EventoJuego evento) {
        return evento.esJefe() ? evento.puntosBase() * (multiplicador - 1) : 0;
    }
}
