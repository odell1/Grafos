public class App {
    public static void main(String[] args) throws Exception {
      
    //Creamos un grafo no di
    Grafo grafo=new Grafo(false); 

    //Agregamos los nodos ---- Las ciudades
    grafo.agregarNodo(1, "Madrid");
    grafo.agregarNodo(2, "Barcelona");
    grafo.agregarNodo(3, "Valencia");
    grafo.agregarNodo(4, "Sevilla");
    grafo.agregarNodo(5, "Bilbao");

    //agregamos las aristas --- Las carreteras
    grafo.agregarArista(1, 2, 620);
    grafo.agregarArista(1, 3, 360); 
    grafo.agregarArista(1, 4, 540);
    grafo.agregarArista(2, 5, 620);
    grafo.agregarArista(2, 3, 360);
    grafo.agregarArista(3, 4,420);
    grafo.agregarArista(4, 5, 720);


    // Mostramos el grafo
    grafo.mostrar();

    //Búsqueda en anchura
    grafo.busquedaProfundidad(1);


    }//main


}//App
