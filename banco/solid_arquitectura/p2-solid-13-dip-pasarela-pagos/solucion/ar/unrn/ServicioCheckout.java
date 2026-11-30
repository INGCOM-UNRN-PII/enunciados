package ar.unrn;

import java.util.Objects;

public class ServicioCheckout {
    private final PasarelaPago pasarela;
    private final RegistroCobros registro;

    public ServicioCheckout(PasarelaPago pasarela, RegistroCobros registro) {
        this.pasarela = Objects.requireNonNull(pasarela);
        this.registro = Objects.requireNonNull(registro);
    }

    public ResultadoCobro procesarPago(String ordenId, String tarjeta, double monto) {
        if (ordenId == null || ordenId.isBlank() || tarjeta == null || tarjeta.isBlank() || monto <= 0) {
            throw new IllegalArgumentException("Datos de pago inválidos");
        }
        ResultadoCobro res = pasarela.cobrar(tarjeta, monto);
        registro.registrar(ordenId, res);
        return res;
    }
}
