package ar.unrn;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.*;

public class BancoWal {
    private record Op(String cuenta, double monto) {}

    private final Path archivoWal;
    private final Map<String, Double> saldos = new HashMap<>();
    private final Map<Long, List<Op>> pendientes = new HashMap<>();
    private long ultimoTxId = 0;

    public BancoWal(Path archivoWal) throws IOException {
        this.archivoWal = Objects.requireNonNull(archivoWal);
        if (Files.exists(archivoWal)) {
            reproducir();
        }
    }

    private void reproducir() throws IOException {
        for (String linea : Files.readAllLines(archivoWal, StandardCharsets.UTF_8)) {
            if (linea.isBlank()) continue;
            String[] p = linea.split("\\|");
            switch (p[0]) {
                case "BEGIN" -> {
                    long id = Long.parseLong(p[1]);
                    ultimoTxId = Math.max(ultimoTxId, id);
                    pendientes.put(id, new ArrayList<>());
                }
                case "DEPOSIT" -> {
                    long id = Long.parseLong(p[1]);
                    pendientes.computeIfAbsent(id, k -> new ArrayList<>())
                              .add(new Op(p[2], Double.parseDouble(p[3])));
                }
                case "COMMIT" -> {
                    long id = Long.parseLong(p[1]);
                    List<Op> ops = pendientes.remove(id);
                    if (ops != null) {
                        for (Op op : ops) {
                            saldos.merge(op.cuenta(), op.monto(), Double::sum);
                        }
                    }
                }
                default -> {}
            }
        }
        pendientes.clear();
    }

    public long iniciarTransaccion() throws IOException {
        long id = ++ultimoTxId;
        pendientes.put(id, new ArrayList<>());
        append("BEGIN|" + id);
        return id;
    }

    public void acreditar(long txId, String cuenta, double monto) throws IOException {
        if (cuenta == null || cuenta.isBlank() || cuenta.contains("|") || monto <= 0) {
            throw new IllegalArgumentException("Datos de acreditación inválidos");
        }
        if (!pendientes.containsKey(txId)) {
            throw new IllegalStateException("Transacción no activa: " + txId);
        }
        append("DEPOSIT|" + txId + "|" + cuenta + "|" + monto);
        pendientes.get(txId).add(new Op(cuenta, monto));
    }

    public void confirmar(long txId) throws IOException {
        List<Op> ops = pendientes.remove(txId);
        if (ops == null) {
            throw new IllegalStateException("Transacción no activa: " + txId);
        }
        append("COMMIT|" + txId);
        for (Op op : ops) {
            saldos.merge(op.cuenta(), op.monto(), Double::sum);
        }
    }

    public double saldo(String cuenta) {
        return saldos.getOrDefault(cuenta, 0.0);
    }

    private void append(String linea) throws IOException {
        if (archivoWal.getParent() != null) Files.createDirectories(archivoWal.getParent());
        Files.writeString(archivoWal, linea + "\n", StandardCharsets.UTF_8, StandardOpenOption.CREATE, StandardOpenOption.APPEND);
    }
}
