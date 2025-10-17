
//Clase para representar un nodo del grafo

public class Nodo {
    int id; //Identificador del nodo
    String nombre;
    
    public Nodo(int id, String nombre){
        this.id=id;
        this.nombre=nombre;

    }//Nodo

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public String toString() {
        return "Nodo [id=" + id + ", nombre=" + nombre + "]";
    }
       


}//Nodo
