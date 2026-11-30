## [2.4] Ascensor y Piso

Un `Piso` solicita un `Ascensor` a través de un `Controlador`.

- El `Piso` envía una señal de llamada.
- El `Controlador` despacha al ascensor más cercano.
- **Desafío:** El ascensor no debe exponer su posición actual; debe responder si "está en condiciones de atender la
  llamada en el piso X".
