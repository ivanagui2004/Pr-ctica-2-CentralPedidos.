
package centralpedidos;

import java.util.concurrent.CountDownLatch;

public class HiloControlado extends Thread {

    private final Object monitor = new Object();
    private boolean pausado = true;
    private volatile boolean finalizado = false;

    private final CountDownLatch puertaInicial = new CountDownLatch(1);

    public HiloControlado(String nombre) {
        super(nombre);
    }

    @Override
    public void run() {
        int contador = 0;

        try {
            synchronized (monitor) {

                // El propio trabajador avisa de que ha llegado
                // a la puerta inicial de pausa.
                puertaInicial.countDown();

                while (pausado && !isInterrupted()) {
                    monitor.wait();
                }
            }

            while (!isInterrupted()) {

                synchronized (monitor) {
                    while (pausado && !isInterrupted()) {
                        monitor.wait();
                    }
                }

                if (isInterrupted()) {
                    break;
                }

                contador++;
                System.out.println(
                        getName() + " trabajando. Contador: " + contador
                );

                Thread.sleep(500);
            }

        } catch (InterruptedException e) {
            interrupt();
            System.out.println(getName() + " ha recibido la interrupción.");

        } finally {
            finalizado = true;
            System.out.println(getName() + " ha terminado.");
        }
    }

    public void esperarLlegada() throws InterruptedException {
        puertaInicial.await();
    }

    public void reanudar() {
        synchronized (monitor) {
            pausado = false;
            monitor.notifyAll();
        }

        System.out.println(getName() + " reanudado.");
    }

    public void pausar() {
        synchronized (monitor) {
            pausado = true;
        }

        System.out.println(getName() + " pausa solicitada.");
    }

    public void finalizar() {
        interrupt();

        synchronized (monitor) {
            pausado = false;
            monitor.notifyAll();
        }

        System.out.println(getName() + " finalización solicitada.");
    }

    public boolean isFinalizado() {
        return finalizado;
    }
}