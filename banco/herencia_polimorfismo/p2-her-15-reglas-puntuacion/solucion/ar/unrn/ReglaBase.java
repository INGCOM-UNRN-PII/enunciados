package ar.unrn;

public class ReglaBase implements ReglaPuntuacion {
    @Override
    public int calcularPuntos(EventoJuego evento) {
        return evento.puntosBase();
    }
}
