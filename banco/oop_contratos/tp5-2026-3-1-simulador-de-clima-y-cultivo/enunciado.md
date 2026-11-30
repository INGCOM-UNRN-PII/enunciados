## [3.1] Simulador de Clima y Cultivo

- Un objeto `Clima` afecta a múltiples `Parcelas`.
- El `Clima` emite eventos (Sequía, Tormenta).
- Cada `Parcela` contiene un `Cultivo` que reacciona de forma autónoma (ej. la Soja sobrevive a la sequía, el Trigo no).
- El `Clima` no debe conocer qué tipo de cultivo hay en cada parcela.
