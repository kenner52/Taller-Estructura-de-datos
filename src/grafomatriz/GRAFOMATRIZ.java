
package grafomatriz;

public class GRAFOMATRIZ {
    private final int numVertices;
    private final int[][] matrizAdyacencia;
    
    public GRAFOMATRIZ(int numVertices) {
        this.numVertices = numVertices;
        this.matrizAdyacencia = new int[numVertices][numVertices];
    }

    public void agregarVertice(int vertice) {
    }

    public void agregarArista(int origen, int destino, int peso) {
        if (origen < 0 || origen >= numVertices || destino < 0 || destino >= numVertices) {
            throw new IllegalArgumentException("Vértice fuera de rango");
        }
        matrizAdyacencia[origen][destino] = peso;
        matrizAdyacencia[destino][origen] = peso;
    }

    public void mostrarMatrizAdyacencia() {
        for (int[] fila : matrizAdyacencia) {
            for (int valor : fila) {
                System.out.print(valor + " ");
            }
            System.out.println();
        }
    }
} 
    
