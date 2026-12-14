
package centralpedidos;

import java.util.concurrent.ArrayBlockingQueue;

public class ConsumidorPedidos extends Thread {

    private final ArrayBlockingQueue<Integer> cola;
    private final EstadisticasPedidos estadisticas;

    public ConsumidorPedidos(String nombre,
                             ArrayBlockingQueue<Integer> cola,
                             EstadisticasPedidos estadisticas) {
        super(nombre);
        this.cola = cola;
        this.estadisticas = estadisticas;
    }

    @Override
    public void run() {
        try {
            while (true) {
                int pedido = cola.take();

                if (pedido == -1) {
                    System.out.println(getName() + " recibe centinela.");
                    break;
                }

                estadisticas.registrarPedido(pedido);

                System.out.println(
                        getName() + " procesa pedido " + pedido
                );
            }

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println(getName() + " interrumpido.");
        }
    }
}
