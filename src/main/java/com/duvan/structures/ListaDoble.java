package com.duvan.structures;

/**
 * Lista doblemente enlazada: cada nodo tiene puntero al siguiente Y al
 * anterior, y se guarda referencia tanto a la cabeza como a la cola.
 *
 * Ventaja sobre la lista simple: agregar al final es O(1) en vez de
 * O(n) (no hay que recorrer toda la lista para llegar al final), y se
 * puede recorrer en ambos sentidos. El costo es más memoria por nodo
 * (un puntero extra) y más cuidado al eliminar, porque hay que
 * reconectar dos enlaces en vez de uno.
 */
public class ListaDoble {
    private Nodo cabeza;
    private Nodo cola;

    /** Agrega un registro al final. O(1) gracias al puntero cola. */
    public void agregar(Registro dato) {
        Nodo nuevo = new Nodo(dato);
        if (cabeza == null) { cabeza = cola = nuevo; return; }
        nuevo.anterior = cola;
        cola.siguiente = nuevo;
        cola = nuevo;
    }

    /** Recorre la lista de principio a fin. */
    public String mostrar() {
        if (cabeza == null) return "Lista vacía";
        StringBuilder sb = new StringBuilder();
        for (Nodo actual = cabeza; actual != null; actual = actual.siguiente) {
            sb.append(actual.dato).append("\n");
        }
        return sb.toString();
    }

    /** Recorre la lista de fin a principio, usando los punteros "anterior". */
    public String mostrarInverso() {
        if (cola == null) return "Lista vacía";
        StringBuilder sb = new StringBuilder();
        for (Nodo actual = cola; actual != null; actual = actual.anterior) {
            sb.append(actual.dato).append("\n");
        }
        return sb.toString();
    }

    /** Busca un registro por id. O(n). */
    public Registro buscar(int id) {
        for (Nodo actual = cabeza; actual != null; actual = actual.siguiente) {
            if (actual.dato.id() == id) return actual.dato;
        }
        return null;
    }

    /**
     * Elimina el registro con el id dado, reconectando los punteros
     * "anterior" y "siguiente" de sus vecinos. Maneja los casos borde
     * de eliminar la cabeza, la cola, o el único elemento de la lista.
     */
    public boolean eliminar(int id) {
        Nodo actual = cabeza;
        while (actual != null && actual.dato.id() != id) actual = actual.siguiente;
        if (actual == null) return false;

        if (actual.anterior != null) actual.anterior.siguiente = actual.siguiente;
        else cabeza = actual.siguiente;

        if (actual.siguiente != null) actual.siguiente.anterior = actual.anterior;
        else cola = actual.anterior;

        return true;
    }
}
