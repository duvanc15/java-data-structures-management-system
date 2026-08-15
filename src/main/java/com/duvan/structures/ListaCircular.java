package com.duvan.structures;

/**
 * Lista circular: en vez de terminar en null, el último nodo apunta
 * de vuelta al primero. Solo se guarda referencia al último nodo
 * ("ultimo"), y desde ahí se llega al primero con "ultimo.siguiente".
 *
 * Esto hace que agregar al final sea O(1) sin necesitar un puntero
 * "cabeza" aparte. La parte delicada es recorrerla: como no hay null
 * que marque el final, hay que guardar el punto de partida y usar un
 * do-while que compare contra ese punto, o el recorrido nunca termina.
 */
public class ListaCircular {
    private Nodo ultimo;

    /** Agrega un registro al final del ciclo. O(1). */
    public void agregar(Registro dato) {
        Nodo nuevo = new Nodo(dato);
        if (ultimo == null) {
            ultimo = nuevo;
            ultimo.siguiente = ultimo;
            return;
        }
        nuevo.siguiente = ultimo.siguiente;
        ultimo.siguiente = nuevo;
        ultimo = nuevo;
    }

    /**
     * Recorre el ciclo completo una sola vez, empezando por el primer
     * nodo (ultimo.siguiente) y parando al volver a ese mismo nodo.
     */
    public String mostrar() {
        if (ultimo == null) return "Lista vacía";
        StringBuilder sb = new StringBuilder();
        Nodo inicio = ultimo.siguiente;
        Nodo actual = inicio;
        do {
            sb.append(actual.dato).append("\n");
            actual = actual.siguiente;
        } while (actual != inicio);
        return sb.toString();
    }

    /** Busca un registro por id recorriendo el ciclo una vez. O(n). */
    public Registro buscar(int id) {
        if (ultimo == null) return null;
        Nodo inicio = ultimo.siguiente;
        Nodo actual = inicio;
        do {
            if (actual.dato.id() == id) return actual.dato;
            actual = actual.siguiente;
        } while (actual != inicio);
        return null;
    }

    public boolean estaVacia() {
        return ultimo == null;
    }
}
