package centralpedidos;

public class Trabajador extends Thread {

    private final int inicio;
    private final int fin;
    private final int[] resultados;
    private final int posicion;

    public Trabajador(String nombre, int inicio, int fin,
                      int[] resultados, int posicion) {
        super(nombre);
        this.inicio = inicio;
        this.fin = fin;
        this.resultados = resultados;
        this.posicion = posicion;
    }

    @Override
    public void run() {
        int suma = 0;

        for (int i = inicio; i <= fin; i++) {
            suma += i;
        }

        resultados[posicion] = suma;

        System.out.println(
                getName() +
                        " | PID: " + ProcessHandle.current().pid() +
                        " | Rango: " + inicio + "-" + fin +
                        " | Resultado: " + suma
        );
    }
}