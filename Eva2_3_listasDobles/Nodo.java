package Eva2_3_listasDobles;

public class Nodo {
    public static void main(String[] args) {
        
    }
        public static class Nodos {
        private int valor; 
        private Nodos siguiente;
        private Nodos anterior;
        public Nodos(){
            this.siguiente = null; 
            this.anterior = null;
        }
        public Nodos(int valor){
            this.valor = valor;
            this.siguiente = null;
            this.anterior = null;
        }
        public int getValor() {
            return valor;
        }
        public void setValor(int valor) {
            this.valor = valor;
        }
        public Nodos getSiguiente() {
            return siguiente;
        }
        public void setSiguiente(Nodos siguiente) {
            this.siguiente = siguiente;
        }
        public Nodos getAnterior() {
            return anterior;
        }
        public void setAnterior(Nodos anterior) {
            this.anterior = anterior;
        }

    }
    
    
}

