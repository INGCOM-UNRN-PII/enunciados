package ar.unrn;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;

public class GestorCoworking {
    private final Map<String, Sala> salas = new HashMap<>();
    private final Map<String, Reserva> reservasPorId = new HashMap<>();

    public void registrarSala(Sala sala) {
        if (sala == null) {
            throw new IllegalArgumentException("Sala nula");
        }
        salas.put(sala.codigo(), sala);
    }

    public Reserva reservar(String id, String codigoSala, String cliente, LocalDateTime inicio, LocalDateTime fin) {
        if (id == null || id.isBlank() || cliente == null || cliente.isBlank() || inicio == null || fin == null) {
            throw new IllegalArgumentException("Parámetros inválidos");
        }
        if (reservasPorId.containsKey(id)) {
            throw new IllegalArgumentException("ID de reserva duplicado");
        }
        Sala sala = salas.get(codigoSala);
        if (sala == null) {
            throw new NoSuchElementException("Sala inexistente: " + codigoSala);
        }
        Duration dur = Duration.between(inicio, fin);
        if (dur.isNegative() || dur.isZero() || dur.toMinutes() % 60 != 0) {
            throw new IllegalArgumentException("La reserva debe ser de horas enteras positivas");
        }
        for (Reserva r : reservasPorId.values()) {
            if (r.codigoSala().equals(codigoSala) && inicio.isBefore(r.fin()) && fin.isAfter(r.inicio())) {
                throw new SolapamientoException("La franja se solapa con la reserva " + r.id());
            }
        }
        double total = dur.toHours() * sala.tarifaHora();
        Reserva nueva = new Reserva(id, codigoSala, cliente, inicio, fin, total);
        reservasPorId.put(id, nueva);
        return nueva;
    }

    public double cancelar(String idReserva, LocalDateTime momentoCancelacion) {
        Reserva r = reservasPorId.remove(idReserva);
        if (r == null) {
            throw new NoSuchElementException("Reserva inexistente");
        }
        if (momentoCancelacion == null) {
            throw new IllegalArgumentException("Momento nulo");
        }
        long horasAntes = Duration.between(momentoCancelacion, r.inicio()).toHours();
        return horasAntes >= 24 ? r.montoTotal() : r.montoTotal() * 0.5;
    }

    public List<Reserva> reservasDeSala(String codigoSala) {
        List<Reserva> res = new ArrayList<>();
        for (Reserva r : reservasPorId.values()) {
            if (r.codigoSala().equals(codigoSala)) {
                res.add(r);
            }
        }
        res.sort(Comparator.comparing(Reserva::inicio));
        return List.copyOf(res);
    }
}
