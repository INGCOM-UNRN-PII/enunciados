package ar.unrn;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Torneo {

    private static final class Acumulado {
        final String nombre;
        int puntos;
        int jugados;
        int gf;
        int gc;

        Acumulado(String nombre) {
            this.nombre = nombre;
        }

        PosicionEquipo aPosicion() {
            return new PosicionEquipo(nombre, puntos, jugados, gf, gc);
        }
    }

    private final Map<String, Acumulado> equipos = new HashMap<>();

    public void inscribirEquipo(String nombre) {
        if (nombre == null || nombre.isBlank() || equipos.containsKey(nombre)) {
            throw new IllegalArgumentException("Equipo inválido o ya inscripto");
        }
        equipos.put(nombre, new Acumulado(nombre));
    }

    public void registrarPartido(String local, String visitante, int golesLocal, int golesVisitante) {
        if (local == null || visitante == null || local.equals(visitante) || golesLocal < 0 || golesVisitante < 0) {
            throw new IllegalArgumentException("Datos de partido inválidos");
        }
        Acumulado eqL = equipos.get(local);
        Acumulado eqV = equipos.get(visitante);
        if (eqL == null || eqV == null) {
            throw new IllegalArgumentException("Equipo no inscripto");
        }
        eqL.jugados++;
        eqV.jugados++;
        eqL.gf += golesLocal;
        eqL.gc += golesVisitante;
        eqV.gf += golesVisitante;
        eqV.gc += golesLocal;

        if (golesLocal > golesVisitante) {
            eqL.puntos += 3;
        } else if (golesVisitante > golesLocal) {
            eqV.puntos += 3;
        } else {
            eqL.puntos += 1;
            eqV.puntos += 1;
        }
    }

    public List<PosicionEquipo> tablaPosiciones() {
        List<PosicionEquipo> tabla = new ArrayList<>(equipos.size());
        for (Acumulado a : equipos.values()) {
            tabla.add(a.aPosicion());
        }
        tabla.sort(Comparator
                .comparingInt(PosicionEquipo::puntos).reversed()
                .thenComparing(Comparator.comparingInt(PosicionEquipo::diferenciaGol).reversed())
                .thenComparing(Comparator.comparingInt(PosicionEquipo::golesFavor).reversed())
                .thenComparing(PosicionEquipo::nombre));
        return List.copyOf(tabla);
    }
}
