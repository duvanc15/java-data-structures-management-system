package com.duvan.structures;

/**
 * Lista enlazada simple: cada nodo apunta solo al siguiente.
 *
 * Insertar al final y buscar/eliminar por id son O(n) porque hay que
 * recorrer la lista desde la cabeza; no hay forma de "saltar" nodos.
 * Es la estructura más simple de las cuatro que usa este proyecto, y
 * sirve como base para entender las otras (doble, circular, árbol).
 */
public class ListaSimple {
    private Nodo cabeza;

    /** Agrega un registro al final de la lista. O(n). */
    public void agregar(Registro dato) {
        Nodo nuevo = new Nodo(dato);
        if (cabeza == null) { cabeza = nuevo; return; }
        Nodo actual = cabeza;
        while (actual.siguiente != null) actual = actual.siguiente;
        actual.siguiente = nuevo;
    }

    /** Devuelve el contenido de la lista en orden, uno por línea. */
    public String mostrar() {
        if (cabeza == null) return "Lista vacía";
        StringBuilder sb = new StringBuilder();
        for (Nodo actual = cabeza; actual != null; actual = actual.siguiente) {
            sb.append(actual.dato).append("\n");
        }
        return sb.toString();
    }

    /** Busca un registro por id. Devuelve null si no existe. O(n). */
    public Registro buscar(int id) {
        for (Nodo actual = cabeza; actual != null; actual = actual.siguiente) {
            if (actual.dato.id() == id) return actual.dato;
        }
        return null;
    }

    /**
     * Elimina el primer registro con el id dado.
     * Devuelve true si lo encontró y eliminó, false si no existía.
     */
    public boolean eliminar(int id) {
        if (cabeza == null) return false;
        if (cabeza.dato.id() == id) { cabeza = cabeza.siguiente; return true; }
        Nodo actual = cabeza;
        while (actual.siguiente != null && actual.siguiente.dato.id() != id) actual = actual.siguiente;
        if (actual.siguiente == null) return false;
        actual.siguiente = actual.siguiente.siguiente;
        return true;
    }

    /** Cuenta cuántos elementos hay en la lista. O(n), no se guarda contador aparte. */
    public int tamano() {
        int contador = 0;
        for (Nodo actual = cabeza; actual != null; actual = actual.siguiente) contador++;
        return contador;
    }
}
