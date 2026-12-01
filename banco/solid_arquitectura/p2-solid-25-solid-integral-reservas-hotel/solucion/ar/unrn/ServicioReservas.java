package ar.unrn;

import java.util.Objects;

public class ServicioReservas {
    private final double precioBaseNoche;
    private final CalculadorTarifa tarifa;
    private final RepositorioReservas repo;
    private final NotificadorReserva notificador;
    private int secuencia = 0;

    public ServicioReservas(double precioBaseNoche, CalculadorTarifa tarifa, RepositorioReservas repo, NotificadorReserva notificador) {
        if (precioBaseNoche <= 0) throw new IllegalArgumentException("Precio base inválido");
        this.precioBaseNoche = precioBaseNoche;
        this.tarifa = Objects.requireNonNull(tarifa);
        this.repo = Objects.requireNonNull(repo);
        this.notificador = Objects.requireNonNull(notificador);
    }

    public Reserva crearReserva(String huesped, int noches) {
        if (huesped == null || huesped.isBlank() || noches < 1) {
            throw new IllegalArgumentException("Datos de reserva inválidos");
        }
        secuencia++;
        double total = tarifa.calcularTotal(noches, precioBaseNoche);
        Reserva r = new Reserva("RES-" + secuencia, huesped, noches, total);
        repo.guardar(r);
        notificador.notificar(r);
        return r;
    }
}
