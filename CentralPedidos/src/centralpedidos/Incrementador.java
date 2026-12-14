
package centralpedidos;

import java.util.concurrent.CyclicBarrier;

public class Incrementador extends Thread {

    private final ContadorCompartido contador;
    private final int cantidad;
    private final boolean seguro;
    private final CyclicBarrier barrera;

    public Incrementador(String nombre,
                         ContadorCompartido contador,
                         int cantidad,
                         boolean seguro,
                         CyclicBarrier barrera) {

        super(nombre);
        this.contador = contador;
        this.cantidad = cantidad;
        this.seguro = seguro;
        this.barrera = barrera;
    }

    @Override
    public void run() {

        try {
            for (int i = 0; i < cantidad; i++) {

                if (seguro) {
                    contador.incrementarSeguro();
                } else {
                    contador.incrementarInseguro(barrera);
                }
            }

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();

        } catch (Exception e) {
            System.out.println(getName() + " error: " + e.getMessage());
        }
    }
}
