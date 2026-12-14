
package centralpedidos;

import java.util.concurrent.CyclicBarrier;
import java.util.concurrent.BrokenBarrierException;

public class ContadorCompartido {

    private int contador = 0;

    // Incremento inseguro
    public void incrementarInseguro(CyclicBarrier barrera)
            throws InterruptedException, BrokenBarrierException {

        int valor = contador;

        // Esperar a que ambos hilos hayan leído el mismo valor
        barrera.await();

        contador = valor + 1;
    }

    // Incremento seguro
    public synchronized void incrementarSeguro() {
        contador++;
    }

    public synchronized int getContador() {
        return contador;
    }

    public synchronized void reiniciar() {
        contador = 0;
    }
}
