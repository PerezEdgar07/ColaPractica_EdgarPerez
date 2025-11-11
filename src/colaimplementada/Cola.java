
package colaimplementada;


public class Cola {

    private Nodo inicio;
    private Nodo fin;
    private int tamaño;

    public Cola() {
        inicio = null;
        fin = null;
        tamaño = 0;
    }

    public boolean encolar(Object dato) {
        Nodo nuevo = new Nodo(dato, null);
        if (isEmpty()) {
            inicio = nuevo;
            fin = nuevo;
        } else {
            fin.setSiguiente(nuevo);
            fin = nuevo;
        }
        tamaño++;
        return true;
    }

    public String desencolar() {
        if (isEmpty()) {
            return "Cola vacía";
        } else {
            Object datoe = inicio.getDato();
            inicio = inicio.getSiguiente();
            tamaño--;
            if (inicio == null) {
                fin = null; // Si se vacía la cola
            }
            return "Valor eliminado: " + datoe;
        }
    }

    public boolean isEmpty() {
        return inicio == null;
    }

    public Object peek() {
        if (isEmpty()) {
            return "Cola vacía";
        }
        return inicio.getDato();
    }

    public boolean isFull() {
        return false; // Una cola dinámica nunca se llena
    }

    public void mostrarNumeros() {
        if (isEmpty()) {
            System.out.println("Cola vacía");
        } else {
            Nodo actual = inicio;
            while (actual != null) {
                System.out.println("Elemento: " + actual.getDato());
                actual = actual.getSiguiente();
            }
        }
    }

    public int getTamaño() {
        return tamaño;
    }

    // Método de prueba
    public void mostrar() {
        encolar(3);
        encolar(6);
        encolar(9);
        System.out.println("NÚMEROS INGRESADOS:");
        mostrarNumeros();
        System.out.println(desencolar());
        System.out.println("¿La cola está vacía? " + isEmpty());
        System.out.println("Primer elemento de la cola: " + peek());
        System.out.println("NÚMEROS RESTANTES:");
        mostrarNumeros();
    }

    public static void main(String[] args) {
        Cola cola = new Cola();
        cola.mostrar();
    }
}
