package ar.unrn;

import java.util.ArrayList;
import java.util.List;

public class TorreControlPistaUnica implements TorreControl {
    private final List<Aeronave> registradas = new ArrayList<>();
    private final List<String> historial = new ArrayList<>();
    private Aeronave ocupante;

    @Override
    public void registrar(Aeronave aeronave) {
        registradas.add(aeronave);
    }

    @Override
    public boolean solicitarAterrizaje(Aeronave aeronave) {
        if (!registradas.contains(aeronave)) {
            throw new IllegalArgumentException("Aeronave no registrada");
        }
        if (ocupante == null) {
            ocupante = aeronave;
            historial.add("ATERRIZA:" + aeronave.matricula());
            return true;
        }
        return false;
    }

    @Override
    public void liberarPista(Aeronave aeronave) {
        if (aeronave.equals(ocupante)) {
            ocupante = null;
            historial.add("DESPEGA:" + aeronave.matricula());
        }
    }

    public List<String> historial() {
        return List.copyOf(historial);
    }
}
