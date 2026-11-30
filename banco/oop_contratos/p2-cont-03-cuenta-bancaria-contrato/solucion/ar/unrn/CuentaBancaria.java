package ar.unrn;

public class CuentaBancaria {
    private final String numero;
    private long saldoCentavos;
    private final long descubiertoPermitidoCentavos;

    public CuentaBancaria(String numero, long saldoInicialCentavos, long descubiertoPermitidoCentavos) {
        if (numero == null || numero.isBlank()) {
            throw new IllegalArgumentException("Número de cuenta obligatorio");
        }
        if (descubiertoPermitidoCentavos < 0) {
            throw new IllegalArgumentException("El descubierto no puede ser negativo");
        }
        if (saldoInicialCentavos < -descubiertoPermitidoCentavos) {
            throw new IllegalArgumentException("El saldo inicial viola el límite de descubierto");
        }
        this.numero = numero;
        this.saldoCentavos = saldoInicialCentavos;
        this.descubiertoPermitidoCentavos = descubiertoPermitidoCentavos;
    }

    public void depositar(long centavos) {
        if (centavos <= 0) {
            throw new IllegalArgumentException("El depósito debe ser positivo");
        }
        saldoCentavos += centavos;
    }

    public void extraer(long centavos) {
        if (centavos <= 0) {
            throw new IllegalArgumentException("La extracción debe ser positiva");
        }
        if (saldoCentavos - centavos < -descubiertoPermitidoCentavos) {
            throw new SaldoInsuficienteException("Saldo y descubierto insuficientes en cuenta " + numero);
        }
        saldoCentavos -= centavos;
    }

    public void transferirA(CuentaBancaria destino, long centavos) {
        if (destino == null || destino == this) {
            throw new IllegalArgumentException("Cuenta destino inválida");
        }
        this.extraer(centavos);
        destino.depositar(centavos);
    }

    public long saldoCentavos() {
        return saldoCentavos;
    }
}
