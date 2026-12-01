package ar.unrn;

import java.io.IOException;
import java.nio.file.Path;

public class BancoWal {
    public BancoWal(Path archivoWal) throws IOException { throw new UnsupportedOperationException("Completar"); }
    public long iniciarTransaccion() throws IOException { throw new UnsupportedOperationException("Completar"); }
    public void acreditar(long txId, String cuenta, double monto) throws IOException { throw new UnsupportedOperationException("Completar"); }
    public void confirmar(long txId) throws IOException { throw new UnsupportedOperationException("Completar"); }
    public double saldo(String cuenta) { throw new UnsupportedOperationException("Completar"); }
}
