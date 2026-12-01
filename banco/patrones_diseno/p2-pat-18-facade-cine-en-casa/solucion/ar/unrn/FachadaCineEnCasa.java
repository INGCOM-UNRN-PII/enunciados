package ar.unrn;

import java.util.Objects;

public class FachadaCineEnCasa {
    private final Proyector proyector;
    private final SistemaAudio audio;
    private final LucesSala luces;

    public FachadaCineEnCasa(Proyector proyector, SistemaAudio audio, LucesSala luces) {
        this.proyector = Objects.requireNonNull(proyector);
        this.audio = Objects.requireNonNull(audio);
        this.luces = Objects.requireNonNull(luces);
    }

    public void iniciarPelicula(String entrada) {
        luces.atenuar(15);
        proyector.encender();
        proyector.seleccionarEntrada(entrada);
        audio.encender();
        audio.fijarVolumen(60);
    }

    public void finalizarPelicula() {
        proyector.apagar();
        audio.apagar();
        luces.encenderAlMaximo();
    }
}
