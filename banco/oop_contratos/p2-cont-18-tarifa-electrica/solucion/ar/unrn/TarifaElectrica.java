package ar.unrn;

import java.util.Objects;

public final class TarifaElectrica {
    private final long cargoFijoCentavos;
    private final long precioKwhBaseCentavos;
    private final int umbralExcedenteKwh;
    private final long precioKwhExcedenteCentavos;

    public TarifaElectrica(long cargoFijoCentavos, long precioKwhBaseCentavos,
                           int umbralExcedenteKwh, long precioKwhExcedenteCentavos) {
        if (cargoFijoCentavos < 0) {
            throw new IllegalArgumentException("El cargo fijo no puede ser negativo");
        }
        if (precioKwhBaseCentavos <= 0 || umbralExcedenteKwh <= 0) {
            throw new IllegalArgumentException("Precio base y umbral deben ser positivos");
        }
        if (precioKwhExcedenteCentavos < precioKwhBaseCentavos) {
            throw new IllegalArgumentException("El precio excedente no puede ser menor al base");
        }
        this.cargoFijoCentavos = cargoFijoCentavos;
        this.precioKwhBaseCentavos = precioKwhBaseCentavos;
        this.umbralExcedenteKwh = umbralExcedenteKwh;
        this.precioKwhExcedenteCentavos = precioKwhExcedenteCentavos;
    }

    public long calcularCostoCentavos(int consumoKwh) {
        if (consumoKwh < 0) {
            throw new IllegalArgumentException("El consumo no puede ser negativo");
        }
        int base = Math.min(consumoKwh, umbralExcedenteKwh);
        int excedente = Math.max(0, consumoKwh - umbralExcedenteKwh);
        return cargoFijoCentavos
                + base * precioKwhBaseCentavos
                + excedente * precioKwhExcedenteCentavos;
    }

    public long cargoFijoCentavos() {
        return cargoFijoCentavos;
    }

    public long precioKwhBaseCentavos() {
        return precioKwhBaseCentavos;
    }

    public int umbralExcedenteKwh() {
        return umbralExcedenteKwh;
    }

    public long precioKwhExcedenteCentavos() {
        return precioKwhExcedenteCentavos;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof TarifaElectrica that)) return false;
        return cargoFijoCentavos == that.cargoFijoCentavos
                && precioKwhBaseCentavos == that.precioKwhBaseCentavos
                && umbralExcedenteKwh == that.umbralExcedenteKwh
                && precioKwhExcedenteCentavos == that.precioKwhExcedenteCentavos;
    }

    @Override
    public int hashCode() {
        return Objects.hash(cargoFijoCentavos, precioKwhBaseCentavos, umbralExcedenteKwh, precioKwhExcedenteCentavos);
    }
}
