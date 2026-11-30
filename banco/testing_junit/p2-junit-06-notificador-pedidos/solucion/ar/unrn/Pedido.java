package ar.unrn;

public class Pedido {
    private final String id;
    private final String emailCliente;
    private final double monto;
    private EstadoPedido estado;

    public Pedido(String id, String emailCliente, double monto) {
        if (id == null || id.isBlank()) throw new IllegalArgumentException("ID obligatorio");
        if (emailCliente == null || emailCliente.isBlank()) throw new IllegalArgumentException("Email obligatorio");
        if (monto <= 0) throw new IllegalArgumentException("Monto positivo");
        this.id = id;
        this.emailCliente = emailCliente;
        this.monto = monto;
        this.estado = EstadoPedido.PENDIENTE;
    }

    public String id() { return id; }
    public String emailCliente() { return emailCliente; }
    public double monto() { return monto; }
    public EstadoPedido estado() { return estado; }

    public void confirmar() {
        if (estado != EstadoPedido.PENDIENTE) {
            throw new IllegalStateException("Solo se puede confirmar un pedido pendiente");
        }
        estado = EstadoPedido.CONFIRMADO;
    }

    public void cancelar() {
        if (estado != EstadoPedido.PENDIENTE) {
            throw new IllegalStateException("Solo se puede cancelar un pedido pendiente");
        }
        estado = EstadoPedido.CANCELADO;
    }
}
