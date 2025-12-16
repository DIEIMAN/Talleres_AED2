package aed;
// elem1.compareTo(elem2) devuelve un entero. Si es mayor a 0, entonces elem1 > elem2

public class ABB<T extends Comparable<T>> implements Conjunto<T> {

    private Nodo raiz;
    private int cardinal;
    private int altura;
   
public ABB() {
    raiz = null;
    cardinal = 0;
    altura = 0;
    }

    

    private class Nodo {
        T valor;
        Nodo izq;
        Nodo der;
        Nodo padre;
         Nodo(T v) {
        valor = v;
        izq = null;
        der = null;
        padre = null;
    }
    }



    public int cardinal() {
        return this.cardinal;
    }


    public Nodo minimoNodo(){
        
        if  (raiz == null){
             return  null;
        }
         Nodo res = raiz;
         while (res.izq != null) { 
             res = res.izq;
    
     }
         return  res;
        
     }
    
    public T minimo(){
        
    //    if  (raiz == null){
    //         return  null;
    //    }
    //     Nodo res = raiz;
    //     while (res.izq != null) { 
    //         res = res.izq;
   
    // }
    //     return  res.valor;
    return minimoNodo().valor;
       
    }

    public T maximo(){
        if  (raiz == null){
            return  null;
       }
        Nodo res = raiz;
        while (res.der != null) { 
            res = res.der;
   
    }
        return  res.valor;
       
    }
    

    public void insertar(T elem){

    raiz= insertarrecursivo(raiz, elem);
    
    }
private Nodo  insertarrecursivo (Nodo actual,T elem){
    if( pertenece(elem)==true){
        return actual;
    }
    
    if(actual == null){
             this.cardinal+=1;
            return new Nodo(elem);
    }
 
     
         
        if (elem.compareTo(actual.valor)<0){
            actual.izq = insertarrecursivo(actual.izq, elem);
            actual.izq.padre=actual;
        }
          if (elem.compareTo(actual.valor)>0){
            actual.der = insertarrecursivo(actual.der, elem);
            actual.der.padre=actual;
        }
     
            return actual; 
    }       

  
    public boolean pertenece(T elem){
        return pertenecerecursivo(raiz,elem);
    }
private boolean  pertenecerecursivo (Nodo actual, T elem){
    boolean res = false;
    if (actual == null){
         res= false;
    }
    else if (actual.valor.compareTo(elem)==0){
         res= true;
    }
    else if (elem.compareTo(actual.valor)<0){
        return pertenecerecursivo(actual.izq, elem);
    }
    else if(elem.compareTo(actual.valor)>0) {
        return pertenecerecursivo(actual.der, elem);
    }
        
return res;
    }


    public void eliminar(T elem){

        raiz = eliminarRecursivo (raiz, elem);
        this.cardinal-=1;
    }
    private Nodo eliminarRecursivo (Nodo actual, T elem) {
        // System.err.println("eliminar recursivo init " + elem.toString());
   
   
    if (elem.compareTo(actual.valor)<0){
        actual.izq=  eliminarRecursivo(actual.izq, elem);
        if (actual.izq != null){
            actual.izq.padre = actual;
        }
        return actual;
    }
    if (elem.compareTo(actual.valor)>0){
        actual.der= eliminarRecursivo(actual.der, elem);
        if (actual.der != null){
            actual.der.padre = actual;
        }
        return actual;
    }
    else{
       
        if(actual.der == null && actual.izq == null){
            return  null;
        }
        if(actual.der == null){
            return actual.izq;
        }
        
        if(actual.izq == null){
            return actual.der;
        }
    
        // System.err.println("eliminar recursivo " + elem.toString());
       
    T valorSucesor =minimoArbol(actual.der);
    
    actual.der= eliminarRecursivo(actual.der, valorSucesor);
    actual.valor = valorSucesor;
}
    return actual;
    }
    private T minimoArbol (Nodo actual){
        return minimoArbolNodo(actual).valor;
    }
    
    private Nodo minimoArbolNodo (Nodo actual){
        while(actual.izq!=null){
            actual= actual.izq;
        }
return actual;
    }
    
    public String toString(){
        String res = "";
        Iterador<T> iterador= this.iterador();
        if(this.raiz == null){
            return "{}";
        }
        if (raiz != null && raiz.izq == null && raiz.der == null){
            return  "{" + raiz.valor + "}";
        }
        else{
            
            while(iterador.haySiguiente()){
               res+= iterador.siguiente();  
            
            if (iterador.haySiguiente()){
                res+= ",";
            }
        }
        }
        
        return "{"+ res  +"}";
    }

    private class ABB_Iterador implements Iterador<T> {
        private Nodo actual;

        // actual.valor = void minimo();
        public ABB_Iterador() {
            actual= minimoNodo();
        }
        


        public boolean haySiguiente() {            
            
            return actual != null ;
        }
    
        public T siguiente() {
            T valor = actual.valor;
        
            if (valor== maximo()){
                actual = null;
                return valor;
            }
            
            
            if(actual.der != null){
                actual = minimoArbolNodo(actual.der);
                return valor;
            }
            // if(actual.der == null && actual.izq == null){
            //     actual=actual.padre;
            //     return actual.valor;
            // }
            boolean segui = true;
            while (actual.padre != null && segui){
                actual=actual.padre;
                
                if(actual.valor.compareTo(valor)>0){
                    segui=false;
                    
                }
            }

            return  valor;
        }
        

    }

    public Iterador<T> iterador() {
        return new ABB_Iterador();
    }
}
    
