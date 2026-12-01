# Write-Ahead Log (WAL) simple con commit y recuperación

Implementá en `ar.unrn` un registro de saldos con Write-Ahead Log (WAL) que soporte transacciones `BEGIN` / `DEPOSIT` / `COMMIT` y recupere solo las transacciones confirmadas (`COMMIT`) al reiniciar.

## Especificación

1. `BancoWal`:
   - Constructor `BancoWal(Path archivoWal)`: si existe, reproduce únicamente las transacciones que tienen `COMMIT` (descartando las que quedaron sin `COMMIT` por un fallo).
   - `long iniciarTransaccion()`: registra `BEGIN|<txId>` y devuelve `txId`.
   - `void acreditar(long txId, String cuenta, double monto)`: valida `monto > 0`, `cuenta` no blanca y registra `DEPOSIT|<txId>|<cuenta>|<monto>`.
   - `void confirmar(long txId)`: registra `COMMIT|<txId>` y aplica los depósitos pendientes de `txId` al saldo en memoria.
   - `double saldo(String cuenta)`: devuelve el saldo confirmado (0.0 si no existe).
