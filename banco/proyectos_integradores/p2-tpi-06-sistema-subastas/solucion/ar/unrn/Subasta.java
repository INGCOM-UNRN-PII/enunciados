package ar.unrn;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class Subasta {
    private final double precioBase;
    private final List<Oferta> ofertas = new ArrayList<>();
    private boolean cerrada;

    public Subasta(String articulo, double precioBase) {
        if (articulo == null || articulo.isBlank() || precioBase <= 0) {
            throw new IllegalArgumentException("Datos de subasta inválidos");
        }
        this.precioBase = precioBase;
    }

    public void ofertar(String postor, double monto) {
        if (cerrada) {
            throw new SubastaException("La subasta ya está cerrada");
        }
        Oferta nueva = new Oferta(postor, monto);
        if (ofertas.isEmpty()) {
            if (monto < precioBase) {
                throw new SubastaException("La oferta inicial debe ser al menos el precio base");
            }
        } else {
            double actual = ofertas.get(ofertas.size() - 1).monto();
            if (monto <= actual) {
                throw new SubastaException("La oferta debe superar la mejor actual");
            }
        }
        ofertas.add(nueva);
    }

    public Optional<Oferta> mejorOferta() {
        if (ofertas.isEmpty()) {
            return Optional.empty();
        }
        return Optional.of(ofertas.get(ofertas.size() - 1));
    }

    public List<Oferta> historial() {
        return List.copyOf(ofertas);
    }

    public Optional<Oferta> cerrar() {
        if (cerrada) {
            throw new SubastaException("La subasta ya fue cerrada");
        }
        cerrada = true;
        return mejorOferta();
    }
}
