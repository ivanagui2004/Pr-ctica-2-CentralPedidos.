# PRUEBAS — Central Pedidos

## Datos de la ejecución

- **Personalización:** Aguilera
- **P:** 8
- **N:** 28 pedidos / identificadores
- **C:** 4 consumidores
- **Capacidad de la cola:** 3
- **Identificadores:** del 1 al 28
- **Suma esperada:** 406
- **Incrementos por hilo en la Parte C:** 1008
- **Incrementos totales esperados en la Parte C:** 2016

## Parte A — Reparto de rangos entre hilos

Se ejecutó el programa con cuatro trabajadores. Cada hilo recibió un rango independiente, sin huecos ni solapamientos, y calculó su suma.

| Hilo | Rango | Suma obtenida |
|---|---:|---:|
| Trabajador-1 | 1–7 | 28 |
| Trabajador-2 | 8–14 | 77 |
| Trabajador-3 | 15–21 | 126 |
| Trabajador-4 | 22–28 | 175 |
| **Total** | **1–28** | **406** |

La suma obtenida coincide con la suma esperada de los números del 1 al 28:

**Resultado: correcto.**

## Parte B — Control de un hilo

Se comprobó el ciclo de control del hilo:

1. Inicio en estado pausado.
2. Espera de la señal de llegada mediante `CountDownLatch`.
3. Reanudación.
4. Solicitud de pausa.
5. Nueva reanudación.
6. Finalización mediante interrupción y espera de terminación con `join()`.

En la ejecución observada, el hilo terminó y el programa indicó `isFinalizado = true`. Los estados consultados con `getState()` fueron observaciones puntuales; pueden variar según el momento de la consulta.

**Resultado: correcto en la ejecución observada.**

## Parte C — Acceso concurrente al contador

Cada uno de los dos hilos realizó 1008 incrementos; el total esperado era 2016.

| Variante | Resultado obtenido | Esperado |
|---|---:|---:|
| Incremento inseguro | 1008 | 2016 |
| Incremento sincronizado | 2016 | 2016 |

La versión insegura perdió actualizaciones debido a la carrera entre lectura y escritura. La versión sincronizada alcanzó el total esperado.

**Resultado:**
- Versión insegura: se reprodujo la pérdida de actualizaciones.
- Versión segura: correcto.

## Parte D — Productor y consumidores

### Modo normal

El productor introdujo los pedidos del 1 al 28 en una `ArrayBlockingQueue` de capacidad 3. Los cuatro consumidores los retiraron y registraron. El orden de procesamiento fue concurrente y no se asumió un orden fijo entre consumidores.

Al finalizar se verificó:

- Cantidad procesada: **28**, esperada **28**.
- Suma procesada: **406**, esperada **406**.
- Frecuencia de cada identificador: **1**.
- Se enviaron cuatro sentinelas `-1`, uno por consumidor, para finalizar la ejecución normal.

**Resultado: correcto; todos los pedidos se procesaron exactamente una vez en la ejecución observada.**

### Modo de error simulado

Se provocó una excepción del productor justo antes de introducir el pedido 5. El manejador de excepciones no capturadas registró el fallo y se interrumpió a los consumidores activos.

Resultado parcial observado:

- Pedidos introducidos/procesados: **1, 2, 3 y 4**.
- Cantidad procesada: **4**.
- Suma procesada: **10**.
- La ejecución se marcó como incompleta/fallida; no se presentó como procesamiento válido de todos los pedidos.

**Resultado: comportamiento de error detectado y ejecución parcial identificada correctamente.**

## Conclusión

En la ejecución compartida:

- La Parte A repartió correctamente los 28 identificadores y obtuvo la suma 406.
- La Parte B completó el ciclo de pausa, reanudación e interrupción.
- La Parte C mostró la pérdida de actualizaciones en la variante insegura y el resultado esperado en la sincronizada.
- La Parte D procesó todos los pedidos una vez en modo normal y detectó explícitamente la ejecución incompleta en el modo de error.

El proceso terminó con código de salida 0 porque el escenario de error simulado fue gestionado por el programa; esto no significa que el modo de error procesara todos los pedidos.

Estas pruebas documentan la salida observada en una ejecución concreta. No garantizan por sí solas el mismo orden de mensajes ni los mismos estados instantáneos de los hilos en todas las ejecuciones.
