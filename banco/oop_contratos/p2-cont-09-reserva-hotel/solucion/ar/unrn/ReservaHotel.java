package ar.unrn;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class ReservaHotel {
    private final String huesped;
    private final int capacidadMaxima;
    private int cantidadHuespedes;
    private final LocalDate ingreso;
    private final LocalDate egreso;
    private final long tarifaPorNocheCentavos;
    private EstadoReserva estado = EstadoReserva.PENDIENTE;

    public ReservaHotel(String huesped, int capacidadMaxima, int cantidadHuespedes,
                        LocalDate ingreso, LocalDate egreso, long tarifaPorNocheCentavos) {
        if (huesped == null || huesped.isBlank()) throw new IllegalArgumentException("Huésped obligatorio");
        if (capacidadMaxima <= 0) throw new IllegalArgumentException("Capacidad positiva");
        if (cantidadHuespedes < 1 || cantidadHuespedes > capacidadMaxima) {
            throw new IllegalArgumentException("Cantidad de huéspedes fuera de capacidad");
        }
        if (ingreso == null || egreso == null || !egreso.isAfter(ingreso)) {
            throw new IllegalArgumentException("El egreso debe ser posterior al ingreso");
        }
        if (tarifaPorNocheCentavos <= 0) throw new IllegalArgumentException("Tarifa positiva");

        this.huesped = huesped;
        this.capacidadMaxima = capacidadMaxima;
        this.cantidadHuespedes = cantidadHuespedes;
        this.ingreso = ingreso;
        this.egreso = egreso;
        this.tarifaPorNocheCentavos = tarifaPorNocheCentavos;
    }

    public void confirmar() {
        if (estado != EstadoReserva.PENDIENTE) {
            throw new IllegalStateException("Solo se confirma una reserva pendiente");
        }
        estado = EstadoReserva.CONFIRMADA;
    }

    public void cancelar() {
        if (estado == EstadoReserva.CANCELADA) {
            throw new IllegalStateException("La reserva ya está cancelada");
        }
        estado = EstadoReserva.CANCELADA;
    }

    public void cambiarHuespedes(int nuevaCantidad) {
        if (estado != EstadoReserva.PENDIENTE) {
            throw new IllegalStateException("Solo se puede modificar una reserva pendiente");
        }
        if (nuevaCantidad < 1 || nuevaCantidad > capacidadMaxima) {
            throw new IllegalArgumentException("Cantidad fuera de capacidad");
        }
        this.cantidadHuespedes = nuevaCantidad;
    }

    public long costoTotalCentavos() {
        long noches = ChronoUnit.DAYS.between(ingreso, egreso);
        return noches * tarifaPorNocheCentavos;
    }

    public EstadoReserva estado() {
        return estado;
    }
}
