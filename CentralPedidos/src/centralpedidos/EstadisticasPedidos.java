
package centralpedidos;

public class EstadisticasPedidos {

    private int cantidadProcesada = 0;
    private int sumaPedidos = 0;
    private final int[] frecuencias;

    public EstadisticasPedidos(int totalPedidos) {
        frecuencias = new int[totalPedidos + 1];
    }

    public synchronized void registrarPedido(int id) {
        cantidadProcesada++;
        sumaPedidos += id;
        frecuencias[id]++;
    }

    public synchronized int getCantidadProcesada() {
        return cantidadProcesada;
    }

    public synchronized int getSumaPedidos() {
        return sumaPedidos;
    }

    public synchronized int[] getFrecuencias() {
        return frecuencias.clone();
    }
}
