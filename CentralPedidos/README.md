# Central Pedidos

Práctica de programación concurrente en Java para la asignatura **Programación de Servicios y Procesos**.

## Personalización

Configuración calculada con el apellido **Aguilera**:

- P = 8.
- N = 20 + P = 28 pedidos.
- C = 2 + (P % 3) = 4 hilos/consumidores, según la parte.
- Capacidad de la cola: 3.
- IDs de pedidos: 1–28.
- Suma esperada de los IDs: N × (N + 1) / 2 = 406.
- Parte C: 1000 + P = 1008 incrementos por hilo; 2016 en total.

## Contenido

- **Parte A — Reparto:** cuatro hilos calculan sumas de rangos contiguos y guardan sus resultados en posiciones independientes de un array. El hilo principal inicia todos y espera con `join()`.
- **Parte B — Control de hilo:** demostración de pausa, reanudación y finalización cooperativa mediante `interrupt()`, monitor, `wait()`/`notifyAll()`, `CountDownLatch` y `join()`.
- **Parte C — Sincronización:** comparación entre un incremento inseguro que permite pérdidas de actualización y otro protegido con `synchronized`. Se usa `CyclicBarrier` para coordinar la demostración de la carrera.
- **Parte D — Productor/consumidores:** productor y cuatro consumidores trabajan con `ArrayBlockingQueue` de capacidad 3. Se comprueban cantidad, suma y frecuencia de pedidos; también se ejecuta un escenario de fallo simulado.

Los resultados concretos de ejecución y las comprobaciones realizadas están documentados en **PRUEBAS.md**.

## Restricciones técnicas

Se utilizan herramientas estándar de Java: `Thread`, `synchronized`, monitores, `wait()`, `notifyAll()`, `CountDownLatch`, `CyclicBarrier`, `ArrayBlockingQueue`, `interrupt()` y `join()`.

No se emplean `ExecutorService`, `CompletableFuture`, streams paralelos ni bibliotecas externas de concurrencia. No se utilizan `Thread.stop()`, `suspend()` ni `resume()`, ni espera activa. Tampoco se presupone un orden fijo de ejecución de los consumidores.

## Cómo ejecutar

1. Abrir el proyecto en IntelliJ IDEA o Eclipse.
2. Comprobar que las clases están en el paquete `centralpedidos`.
3. Ejecutar `Main.java`.
4. Consultar **PRUEBAS.md** para conocer los escenarios verificados y sus resultados.

---
Proyecto académico: CentralPedidos.