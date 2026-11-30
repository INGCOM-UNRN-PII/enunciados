## [3.4] Sistema de Logística de Paquetes

- `Paquete`, `Camion`, `CentroDistribución`.
- El `Camion` solo acepta paquetes si su volumen interno lo permite.
- El `CentroDistribucion` intenta cargar el `Paquete`. El `Camion` rechaza la carga si no hay espacio, y el `Centro`
  debe reaccionar ante ese rechazo.
