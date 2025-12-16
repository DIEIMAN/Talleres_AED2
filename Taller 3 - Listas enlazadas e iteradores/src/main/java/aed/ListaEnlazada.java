package aed;

public class ListaEnlazada<T> implements Secuencia<T> {
    // Completar atributos privados
    Nodo head;
    Nodo tail;
    int size;

    private class Nodo {
        Nodo siguiente;
        Nodo anterior;
        T data;

        private Nodo(T elem) {
            this.data = elem;
        }
        
    }

    public ListaEnlazada() {
       head = null;
       tail = null;
       size = 0;
    }

    public int longitud() {
        return this.size;
        
    }

    public void agregarAdelante(T elem) {
        Nodo nuevoNodo = new Nodo(elem);
        if (longitud() == 0){
            head = nuevoNodo;
            head.siguiente = null;
            tail = nuevoNodo;
            tail.anterior = null;
        }else {
            nuevoNodo.siguiente= head;
            head.anterior = nuevoNodo;
            head = nuevoNodo;
        }
        this.size+=1;
    }

    public void agregarAtras(T elem) {
        Nodo nuevoNodo = new Nodo(elem);
        if(head == null){
            head = nuevoNodo;
            tail = nuevoNodo;
        }        
        else{
            Nodo actual = head;
            while ( actual.siguiente != null){
                actual = actual.siguiente;
            }
            actual.siguiente = nuevoNodo;
            nuevoNodo.anterior = actual;
        }    
        size+=1;
        tail = nuevoNodo;
       }
    

    public T obtener(int i) {
       Nodo actual = head;
       int contador = 0;
       while (contador != i) {
        contador+=1;
        actual= actual.siguiente;
        
       }
       return actual.data;
    }

    public void eliminar(int i) {
        Nodo actual = head;
        int contador = 0;
        while (contador != i){
            contador +=1;
            actual = actual.siguiente;
        }
        if (actual==tail){
            tail = actual.anterior;
            if(tail!=null){
            tail.siguiente = null;
            }
        }
        if (actual == head){
            head = actual.siguiente;
            if(head != null){
            head.anterior = null;
            }
        }
        else{
            if (actual.anterior != null){
                actual.anterior.siguiente= actual.siguiente;
            }
            if (actual.siguiente!=null){
                actual.siguiente.anterior = actual.anterior;
            }
        }
        this.size -=1;
    }

    public void modificarPosicion(int indice, T elem) {
        Nodo actual = head;
        int contador = 0;
        while (contador != indice) {
         contador+=1;
         actual= actual.siguiente;
        }
        actual.data = elem;
    }

    public ListaEnlazada(ListaEnlazada<T> lista) {
     ListaEnlazada<T> res = new ListaEnlazada<>();
     Iterador<T> iter = lista.iterador();
     while(iter.haySiguiente()){
        T temp = iter.siguiente();
        res.agregarAtras(temp);

     }
     head = res.head;
     tail = res.tail;
     size = res.size;
    }
    
    @Override
    public String toString() {
        String res = "[";
        Iterador<T> iter = this.iterador();
        while (iter.haySiguiente()) { 
            T elem = iter.siguiente();
            res += elem.toString();
            if(iter.haySiguiente()){
                res+= ", "; 
        
        }

       
    
    }
    res+= "]";
    return res;
    }
    private class ListaIterador implements Iterador<T> {
    	// Completar atributos privados
        Nodo dedito;
        int indice = 0;

        ListaIterador(){
            dedito = head;
        }
        public boolean haySiguiente() {
	    //   if (dedito == null ){
        //     return  false;
        //   }
        //   else{
        //     return  dedito.siguiente != null; 
        // }
        return indice <= size - 1;
        }
        
        public boolean hayAnterior() {
	        // if (dedito == null ){
            //     return  false;
            // }
            // else{
            // return   dedito.anterior != null;
            // }
            return indice > 0;
        }

        public T siguiente() {
            T dataActual = dedito.data;
	        dedito = dedito.siguiente;
            indice +=1;
            return dataActual;
        }
        

        public T anterior() {
            // T dataActual = dedito.data;
            if (indice == size){
                dedito = tail;
            }else{
                dedito = dedito.anterior;
            }
            indice -=1;
           return dedito.data;
        }
    }

    public Iterador<T> iterador() {
	   return new ListaIterador();
    }

}
