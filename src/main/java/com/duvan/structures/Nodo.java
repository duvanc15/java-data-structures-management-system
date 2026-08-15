package com.duvan.structures;

/**
 * Nodo genérico para las listas enlazadas (simple, doble y circular).
 * El campo "anterior" solo se usa en ListaDoble; en ListaSimple y
 * ListaCircular queda siempre en null y se ignora, para no tener que
 * mantener tres clases de nodo casi idénticas.
 */
public class Nodo {
    Registro dato;
    Nodo siguiente;
    Nodo anterior;

    public Nodo(Registro dato) { this.dato = dato; }
}
