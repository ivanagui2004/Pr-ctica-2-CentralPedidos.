
package centralpedidos;

public class Main {

    public static void main(String[] args) {

        System.out.println(" PARTE A");
        parteA();

        System.out.println("\n PARTE B");
        parteB();

        System.out.println("\n PARTE C");
        parteC();

        System.out.println("\n PARTE D");
        parteD();

        System.out.println("\n PRÁCTICA");
        System.out.println("Partes A, B, C y D ejecutadas.");
    }

    // PARTE A

    public static void parteA() {

        int N = 28;
        int C = 4;

        int[] resultados = new int[C];
        Trabajador[] trabajadores = new Trabajador[C];

        int pedidosPorTrabajador = N / C;
        int resto = N % C;

        int inicio = 1;

        for (int i = 0; i < C; i++) {

            int cantidad = pedidosPorTrabajador;

            if (i < resto) {
                cantidad++;
            }

            int fin = inicio + cantidad - 1;

            trabajadores[i] = new Trabajador(
                    "Trabajador-" + (i + 1),
                    inicio,
                    fin,
                    resultados,
                    i
            );

            trabajadores[i].start();

            inicio = fin + 1;
        }

        for (int i = 0; i < C; i++) {
            try {
                trabajadores[i].join();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.out.println("Hilo principal interrumpido.");
                return;
            }
        }

        int sumaTotal = 0;

        for (int resultado : resultados) {
            sumaTotal += resultado;
        }

        int esperado = N * (N + 1) / 2;

        System.out.println("\nSuma obtenida: " + sumaTotal);
        System.out.println("Suma esperada: " + esperado);

        if (sumaTotal == esperado) {
            System.out.println("Parte A correcta.");
        } else {
            System.out.println("Error en Parte A.");
        }
    }

    // PARTE B

    public static void parteB() {

        HiloControlado trabajador =
                new HiloControlado("Trabajador-Controlado");

        trabajador.start();

        System.out.println("Hilo creado inicialmente pausado.");

        try {

            trabajador.esperarLlegada();

            System.out.println(
                    "Latch confirma llegada al punto de pausa inicial."
            );

            System.out.println(
                    "Estado observado inicialmente: "
                            + trabajador.getState()
            );

            trabajador.reanudar();

            Thread.sleep(2000);

            trabajador.pausar();

            Thread.sleep(700);

            System.out.println(
                    "Estado observado tras solicitar pausa: "
                            + trabajador.getState()
            );

            Thread.sleep(1300);

            trabajador.reanudar();

            System.out.println(
                    "Estado observado tras reanudar: "
                            + trabajador.getState()
            );

            Thread.sleep(2000);

            trabajador.finalizar();
            trabajador.join();

            System.out.println(
                    "Estado observado al finalizar: "
                            + trabajador.getState()
            );

            System.out.println(
                    "¿Ha finalizado?: " + trabajador.isFinalizado()
            );

        } catch (InterruptedException e) {

            Thread.currentThread().interrupt();
            trabajador.finalizar();

            try {
                trabajador.join();
            } catch (InterruptedException ex) {
                Thread.currentThread().interrupt();
            }
        }

        System.out.println("Prueba de Parte B finalizada.");
    }

    // PARTE C

    public static void parteC() {

        int incrementosPorHilo = 1008;
        int esperado = incrementosPorHilo * 2;

        // VERSION INSEGURA

        ContadorCompartido contadorInseguro =
                new ContadorCompartido();

        java.util.concurrent.CyclicBarrier barrera =
                new java.util.concurrent.CyclicBarrier(2);

        Incrementador hilo1 = new Incrementador(
                "Incrementador-1",
                contadorInseguro,
                incrementosPorHilo,
                false,
                barrera
        );

        Incrementador hilo2 = new Incrementador(
                "Incrementador-2",
                contadorInseguro,
                incrementosPorHilo,
                false,
                barrera
        );

        hilo1.start();
        hilo2.start();

        try {
            hilo1.join();
            hilo2.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return;
        }

        System.out.println("---- Versión insegura ----");
        System.out.println("Contador obtenido: "
                + contadorInseguro.getContador());
        System.out.println("Contador esperado: " + esperado);

        // VERSION SEGURA

        ContadorCompartido contadorSeguro =
                new ContadorCompartido();

        Incrementador hilo3 = new Incrementador(
                "Incrementador-3",
                contadorSeguro,
                incrementosPorHilo,
                true,
                null
        );

        Incrementador hilo4 = new Incrementador(
                "Incrementador-4",
                contadorSeguro,
                incrementosPorHilo,
                true,
                null
        );

        hilo3.start();
        hilo4.start();

        try {
            hilo3.join();
            hilo4.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return;
        }

        System.out.println("---- Versión segura ----");
        System.out.println("Contador obtenido: "
                + contadorSeguro.getContador());
        System.out.println("Contador esperado: " + esperado);

        if (contadorSeguro.getContador() == esperado) {
            System.out.println("Versión segura correcta.");
        }
    }

    // PARTE D

    public static void parteD() {

        System.out.println("\n--- MODO NORMAL ---");
        ejecutarPedidos(false);

        System.out.println("\n--- MODO ERROR ---");
        ejecutarPedidos(true);
    }

    public static void ejecutarPedidos(boolean provocarError) {

        final int N = 28;
        final int C = 4;

        java.util.concurrent.ArrayBlockingQueue<Integer> cola =
                new java.util.concurrent.ArrayBlockingQueue<>(3);

        EstadisticasPedidos estadisticas =
                new EstadisticasPedidos(N);

        java.util.concurrent.atomic.AtomicBoolean fallo =
                new java.util.concurrent.atomic.AtomicBoolean(false);

        ConsumidorPedidos[] consumidores =
                new ConsumidorPedidos[C];

        for (int i = 0; i < C; i++) {
            consumidores[i] = new ConsumidorPedidos(
                    "Consumidor-" + (i + 1),
                    cola,
                    estadisticas
            );
        }

        ProductorPedidos productor =
                new ProductorPedidos(cola, N, C, provocarError);

        productor.setUncaughtExceptionHandler((hilo, error) -> {
            System.out.println("Error del productor: "
                    + error.getMessage());

            fallo.set(true);

            // Interrumpir consumidores para evitar bloqueos
            for (ConsumidorPedidos consumidor : consumidores) {
                consumidor.interrupt();
            }
        });

        for (ConsumidorPedidos consumidor : consumidores) {
            consumidor.start();
        }

        productor.start();

        try {
            productor.join(5000);

            if (productor.isAlive()) {
                fallo.set(true);
                productor.interrupt();
            }

            productor.join(2000);

            for (ConsumidorPedidos consumidor : consumidores) {
                consumidor.join(3000);
            }

            // Si quedan hilos activos, solicitar su interrupción
            for (ConsumidorPedidos consumidor : consumidores) {
                if (consumidor.isAlive()) {
                    fallo.set(true);
                    consumidor.interrupt();
                }
            }

            for (ConsumidorPedidos consumidor : consumidores) {
                consumidor.join(2000);
            }

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            fallo.set(true);

            productor.interrupt();

            for (ConsumidorPedidos consumidor : consumidores) {
                consumidor.interrupt();
            }
        }

        boolean hilosTerminados = !productor.isAlive();

        for (ConsumidorPedidos consumidor : consumidores) {
            if (consumidor.isAlive()) {
                hilosTerminados = false;
            }
        }

        System.out.println("Pedidos procesados: "
                + estadisticas.getCantidadProcesada());

        System.out.println("Suma procesada: "
                + estadisticas.getSumaPedidos());

        if (!provocarError && !fallo.get() && hilosTerminados) {

            boolean frecuenciasCorrectas = true;

            int[] frecuencias = estadisticas.getFrecuencias();

            for (int id = 1; id <= N; id++) {
                if (frecuencias[id] != 1) {
                    frecuenciasCorrectas = false;
                    System.out.println(
                            "Frecuencia incorrecta para pedido " + id
                    );
                }
            }

            if (estadisticas.getCantidadProcesada() == N
                    && estadisticas.getSumaPedidos() == N * (N + 1) / 2
                    && frecuenciasCorrectas) {

                System.out.println(
                        "Modo normal correcto: todos los pedidos procesados una vez."
                );

            } else {
                System.out.println("Verificación normal incorrecta.");
            }

        } else {
            System.out.println(
                    "Ejecución incompleta o fallida. No se considera resultado válido."
            );
        }

        if (!hilosTerminados) {
            System.out.println(
                    "Aviso: algún hilo no terminó dentro del tiempo límite."
            );
        }
    }
}
