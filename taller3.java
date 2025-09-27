package aed;

public class ListaEnlazada<T> {
    private Nodo primero;
    private Nodo ultimo;
    private int longitud;

    private class Nodo {
        T valor;
        Nodo siguiente;
        Nodo anterior;

        Nodo(T V) {
            valor = V;
    }
    }
    public ListaEnlazada() {
        this.primero = null;
        this.ultimo = null;
        this.longitud = 0;
    }

    public int longitud() {
        return this.longitud;
    }

    public void agregarAdelante(T elem) {
        Nodo actual = new Nodo(elem);
        if (primero == null){
            primero = actual;
            ultimo = actual;
        }
        else{
            Nodo segundo = primero;
            primero = actual;
            primero.siguiente = segundo;
            segundo.anterior = primero;
        }
        longitud = longitud + 1;
    }

    public void agregarAtras(T elem) {
        Nodo actual = new Nodo(elem);
        if (primero == null && ultimo == null){
            primero = actual;
            ultimo = actual;
        }
        else if (primero != null && longitud == 1){
            ultimo = actual;
            actual.anterior = primero;
            primero.siguiente = ultimo;
        }
        else{
            Nodo anteultimo = ultimo;
            ultimo = actual;
            ultimo.anterior = anteultimo;
            anteultimo.siguiente = ultimo;
            
        }
        longitud = longitud + 1;
    }

    public T obtener(int i) {
        int contador = 0;
        Nodo res = primero;
        while (contador < i){
            res = res.siguiente;
            contador++;
        }
        return res.valor;
    }

    public void eliminar(int i) {
        int contador = 0;
        Nodo res = primero;
        while (contador < i){
            res = res.siguiente;
            contador++;
        }
        Nodo previo = res.anterior;
        Nodo siguiente = res.siguiente;
        if (previo != null && siguiente != null){
        previo.siguiente = siguiente;
        siguiente.anterior = previo;
        res.siguiente = null;
        res.anterior = null;
        longitud = longitud - 1;
        }
        else if (previo != null && siguiente == null){
            previo.siguiente = null;
            longitud = longitud - 1;
        }
        else if (previo == null && siguiente != null){
            siguiente.anterior = null;
            primero = siguiente;
            longitud = longitud - 1;
        }
        else{
            primero = null;
            ultimo = null;
            longitud = 0;
        }
    }

    public void modificarPosicion(int indice, T elem) {
        int contador = 0;
        Nodo res = primero;
        while (contador < indice){
            res = res.siguiente;
            contador++;
        }
        res.valor = elem;
    }

    public ListaEnlazada(ListaEnlazada<T> lista) {
        Nodo actual = lista.primero;
        while (actual != null){
            agregarAtras(actual.valor);
            actual = actual.siguiente;
        }
    }
    
    
    @Override
    public String toString() {
        String res = "[";
        Nodo actual = primero;
        while(actual != null){
            if (actual.siguiente != null){
            String agregar = actual.valor.toString();
            res += agregar;
            res += ", ";
            actual = actual.siguiente;
            }
            else{
                String agregar = actual.valor.toString();
                res += agregar;
                actual = actual.siguiente;
            }
        }
        res += "]";
        return res;
    }

    public class ListaIterador{
    	private Nodo anterior;
        private Nodo siguiente;
        
        public ListaIterador(){
            anterior = null;
            siguiente = primero;
        }
        public boolean haySiguiente() {
	        return siguiente != null;
        }
        
        public boolean hayAnterior() {
	        return anterior != null;
        }

        public T siguiente() {
	        Nodo actual = siguiente;
            siguiente = siguiente.siguiente;
            anterior = actual;
            return actual.valor;
        }
        

        public T anterior() {
	        Nodo actual = anterior;
            anterior = anterior.anterior;
            siguiente = actual;
            return actual.valor;
        }
    }

    public ListaIterador iterador() {
	    return new ListaIterador() ;
    }

}
