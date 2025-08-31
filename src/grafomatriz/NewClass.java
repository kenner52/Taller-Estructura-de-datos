
package grafomatriz;

public class NewClass {
    public static void main(String[] args) {
      
        GRAFOMATRIZ grafo = new GRAFOMATRIZ(4); 
        grafo.agregarArista(0, 1, 1);  
        grafo.agregarArista(1, 2, 1);  
        grafo.agregarArista(2, 3, 1);  
        grafo.agregarArista(3, 0, 1);  
        System.out.println("Matriz de adyacencia del grafo:");
        grafo.mostrarMatrizAdyacencia();
    }
}
