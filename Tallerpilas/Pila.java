public class Pila<T> {

    private Nodo cima;
    private int tamanio;


    private class Nodo {
        T dato; // Dato almacenado en el nodo
        Nodo siguiente; // Referencia al siguiente nodo


        Nodo(T dato) {
            this.dato = dato;
            this.siguiente = null;
        }
    }

    public boolean isEmpty() {
        return cima == null;
    }


    public void push(T dato) {
        Nodo nuevo = new Nodo(dato); 
        nuevo.siguiente = cima;      // El nuevo nodo apunta a la cima actual
        cima = nuevo;            
        tamanio++;                
    }

    public T pop() {
        if (isEmpty()) {          
            return null;
        }
        T dato = cima.dato;        
        cima = cima.siguiente;      // Se actualiza la cima al siguiente nodo
        tamanio--;                  
        return dato;               
    }

    public T peek() {
        if (isEmpty()) {             
            return null;
        }
        return cima.dato;          
    }

    public int size() {
        return tamanio;
    }
}