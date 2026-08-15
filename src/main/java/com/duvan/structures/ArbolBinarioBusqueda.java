package com.duvan.structures;

/**
 * Árbol binario de búsqueda (BST) ordenado por el id del registro:
 * todo lo menor que un nodo queda en su subárbol izquierdo, todo lo
 * mayor en el derecho.
 *
 * Esto hace que buscar, insertar y calcular la altura sean O(log n)
 * en el caso promedio, mucho mejor que el O(n) de las listas — pero
 * solo si el árbol queda balanceado. Si los ids se insertan ya
 * ordenados (1, 2, 3, 4...), el árbol degenera en una lista y todo
 * vuelve a ser O(n). Esta implementación no rebalancea, así que ese
 * caso extremo queda como limitación conocida.
 *
 * Los tres recorridos clásicos sirven para cosas distintas:
 *   - Inorden (izq, nodo, der): devuelve los ids en orden ascendente.
 *   - Preorden (nodo, izq, der): útil para reconstruir el árbol tal cual.
 *   - Postorden (izq, der, nodo): útil para liberar/procesar hojas primero.
 */
public class ArbolBinarioBusqueda {
    private NodoArbol raiz;

    /**
     * Inserta un registro según su id. Si el id ya existe, no hace
     * nada (no reemplaza el dato existente).
     */
    public void insertar(Registro dato) {
        raiz = insertarRec(raiz, dato);
    }

    private NodoArbol insertarRec(NodoArbol nodo, Registro dato) {
        if (nodo == null) return new NodoArbol(dato);
        if (dato.id() < nodo.dato.id()) nodo.izquierdo = insertarRec(nodo.izquierdo, dato);
        else if (dato.id() > nodo.dato.id()) nodo.derecho = insertarRec(nodo.derecho, dato);
        return nodo;
    }

    /** Recorrido inorden: devuelve los registros ordenados por id ascendente. */
    public String inorden() {
        StringBuilder sb = new StringBuilder();
        inorden(raiz, sb);
        return sb.isEmpty() ? "Árbol vacío" : sb.toString();
    }

    private void inorden(NodoArbol nodo, StringBuilder sb) {
        if (nodo == null) return;
        inorden(nodo.izquierdo, sb);
        sb.append(nodo.dato).append("\n");
        inorden(nodo.derecho, sb);
    }

    /** Recorrido preorden: primero el nodo, luego izquierda, luego derecha. */
    public String preorden() {
        StringBuilder sb = new StringBuilder();
        preorden(raiz, sb);
        return sb.isEmpty() ? "Árbol vacío" : sb.toString();
    }

    private void preorden(NodoArbol nodo, StringBuilder sb) {
        if (nodo == null) return;
        sb.append(nodo.dato).append("\n");
        preorden(nodo.izquierdo, sb);
        preorden(nodo.derecho, sb);
    }

    /**
     * Busca un registro por id aprovechando el orden del árbol: en
     * cada nodo descarta la mitad del árbol que no puede contener el
     * id buscado. O(log n) si el árbol está balanceado.
     */
    public Registro buscar(int id) {
        return buscarRec(raiz, id);
    }

    private Registro buscarRec(NodoArbol nodo, int id) {
        if (nodo == null) return null;
        if (id == nodo.dato.id()) return nodo.dato;
        return id < nodo.dato.id() ? buscarRec(nodo.izquierdo, id) : buscarRec(nodo.derecho, id);
    }

    /** Altura del árbol (un solo nodo = altura 0, árbol vacío = -1). */
    public int altura() {
        return alturaRec(raiz);
    }

    private int alturaRec(NodoArbol nodo) {
        if (nodo == null) return -1;
        return 1 + Math.max(alturaRec(nodo.izquierdo), alturaRec(nodo.derecho));
    }

    public boolean estaVacio() {
        return raiz == null;
    }

    /** Recorrido postorden: primero izquierda, luego derecha, al final el nodo. */
    public String postorden() {
        StringBuilder sb = new StringBuilder();
        postorden(raiz, sb);
        return sb.isEmpty() ? "Árbol vacío" : sb.toString();
    }

    private void postorden(NodoArbol nodo, StringBuilder sb) {
        if (nodo == null) return;
        postorden(nodo.izquierdo, sb);
        postorden(nodo.derecho, sb);
        sb.append(nodo.dato).append("\n");
    }
}
