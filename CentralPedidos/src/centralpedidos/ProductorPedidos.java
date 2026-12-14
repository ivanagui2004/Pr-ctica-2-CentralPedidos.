
package centralpedidos;

import java.util.concurrent.ArrayBlockingQueue;

public class ProductorPedidos extends Thread {

    private final ArrayBlockingQueue<Integer> cola;
    private final int totalPedidos;
    private final int consumidores;
    private final boolean provocarError;

    public ProductorPedidos(ArrayBlockingQueue<Integer> cola,
                            int totalPedidos,
                            int consumidores,
                            boolean provocarError) {
        super("Productor");
        this.cola = cola;
        this.totalPedidos = totalPedidos;
        this.consumidores = consumidores;
        this.provocarError = provocarError;
    }

    @Override
    public void run() {
        try {
            for (int id = 1; id <= totalPedidos; id++) {

                // Simular fallo justo antes de introducir el pedido 5
                if (provocarError && id == 5) {
                    throw new RuntimeException(
                            "Fallo simulado antes de introducir el pedido 5"
                    );
                }

                cola.put(id);
                System.out.println("Productor introduce pedido " + id);
            }

            // Un centinela por consumidor
            for (int i = 0; i < consumidores; i++) {
                cola.put(-1);
            }

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
