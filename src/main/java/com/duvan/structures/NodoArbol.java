package com.duvan.structures;

/** Nodo del árbol binario de búsqueda, con hijo izquierdo y derecho. */
public class NodoArbol {
    Registro dato;
    NodoArbol izquierdo;
    NodoArbol derecho;

    public NodoArbol(Registro dato) { this.dato = dato; }
}
