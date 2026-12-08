package Eva2_3_listasDobles;
import Eva2_3_listasDobles.Nodo.Nodos;

public class Listasimple {
    private Nodos inicio;
    private Nodos fin;

    public Listasimple(){
        inicio = null; 
        fin = null;
    }
    public void agregar(int valor){
        Nodos nuevo = new Nodos(valor);
        if (inicio == null){ 
            inicio = nuevo;
            fin = nuevo;
        } else{
            Nodos temp = fin; 
            temp.setSiguiente(nuevo);
            fin = nuevo;
        }
    }
    
    public void imprimir(){
        Nodos  temp = inicio;
        while (temp != null) {
            System.out.print("["+ temp.getValor() + " ] ");
            temp = temp.getSiguiente();
        }
    }
    public void imprimirInv(){
        
        for (int i = longitud() - 1; i >= 0; i--) { 
        Nodos temp = inicio;
        for (int j = 0; j < i; j++) {
            temp = temp.getSiguiente();
        }
        System.out.print("[" + temp.getValor() + "] ");
    }
    System.out.println();
    }
    
    public int longitud(){
        Nodos temp = inicio;
        int cont = 0;
        while (temp != null) {
            cont++;
            temp = temp.getSiguiente();
        }
        return cont;
    }
    public int longitud2(){
       return this.longitud();
    }
    public boolean listaVacia(){
         if (inicio == null){ 
            return true;
         }else 
            return false;

        }
    public void vaciarLista(){
        inicio = null;
        fin = null;
    }
    public int valorEn(int posicion ) {
        posicion = posicion - 1; 
        if (posicion < -1 || posicion >= longitud()) {
            throw new IndexOutOfBoundsException("Posición inválida: " + (posicion + 1));
        }
        Nodos temp = inicio;
        for (int i = -1; i < posicion; i++) {
            temp = temp.getSiguiente();
        }
        return temp.getValor();
    }


public int encontrarValor(int valor) {
    Nodos temp = inicio; 
    int posicion = 0;
    while (temp != null) {
        if (temp.getValor() == valor) {
            return posicion; 
        }
        temp = temp.getSiguiente();
        posicion++;
    }
    System.out.println("Valor " + valor + " no encontrado en la lista"); // Valor no encontrado
    return -1; 
}

public void insertarEn(int valor, int posicion) {
    if (posicion < 0 || posicion > longitud()) {
        throw new IndexOutOfBoundsException("Posición inválida: " + posicion);
    }
    
    Nodos nuevo = new Nodos(valor);
    
    if (posicion == 0) { 
        nuevo.setSiguiente(inicio);
        inicio = nuevo;
        if (fin == null) { 
            fin = nuevo;
        }
    } else if (posicion == longitud()) { 
        fin.setSiguiente(nuevo);
        fin = nuevo;
    } else { 
        Nodos temp = inicio;
        for (int i = 0; i < posicion - 1; i++) {
            temp = temp.getSiguiente();
        }
        nuevo.setSiguiente(temp.getSiguiente());
        temp.setSiguiente(nuevo);
        }
    }

public void borrarEn(int posicion){
    if (posicion <0 || posicion >= longitud()){
        throw new IndexOutOfBoundsException("Posición inválida: " + posicion);
    } else if (posicion == 0) { 
        inicio = inicio.getSiguiente();
        if (inicio == null) { 
            fin = null;
        }
    } else {
        Nodos temp = inicio;
        for (int i = 0; i < posicion - 1; i++) {
            temp = temp.getSiguiente();
        }
        temp.setSiguiente(temp.getSiguiente().getSiguiente());
        
        if (temp.getSiguiente() == null) { 
            fin = temp;
        }
    }
}
}
