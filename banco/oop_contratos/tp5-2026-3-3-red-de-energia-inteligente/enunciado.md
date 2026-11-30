## [3.3] Red de Energía Inteligente

- `Generador`, `Transformador`, `Consumidor`.
- Si un `Consumidor` requiere más potencia, el `Transformador` debe autorizarlo solo si el `Generador` tiene excedente.
- En caso de crisis, el `Transformador` desconecta consumidores según prioridad.
- **Restricción:** No debe haber un objeto central que sume consumos; la red debe gestionarse por mensajería entre
  niveles.
