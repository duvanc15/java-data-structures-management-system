package com.duvan.structures;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ListaCircularTest {

    @Test
    void listaNuevaEstaVacia() {
        ListaCircular lista = new ListaCircular();
        assertTrue(lista.estaVacia());
        assertEquals("Lista vacía", lista.mostrar());
    }

    @Test
    void agregarUnElementoDejaDeEstarVacia() {
        ListaCircular lista = new ListaCircular();
        lista.agregar(new Registro(1, "Único"));
        assertFalse(lista.estaVacia());
    }

    @Test
    void elRecorridoNoSeQuedaEnBucleInfinito() {
        // Esta prueba en realidad valida que mostrar() termina: si el
        // enlace circular estuviera mal armado, el bucle do-while nunca
        // pararía y el test haría timeout.
        ListaCircular lista = new ListaCircular();
        lista.agregar(new Registro(1, "Uno"));
        lista.agregar(new Registro(2, "Dos"));
        lista.agregar(new Registro(3, "Tres"));

        String resultado = lista.mostrar();
        assertTrue(resultado.contains("Uno"));
        assertTrue(resultado.contains("Dos"));
        assertTrue(resultado.contains("Tres"));
    }

    @Test
    void buscarEncuentraCualquierNodoDelCiclo() {
        ListaCircular lista = new ListaCircular();
        lista.agregar(new Registro(10, "A"));
        lista.agregar(new Registro(20, "B"));
        lista.agregar(new Registro(30, "C"));

        assertNotNull(lista.buscar(10));
        assertNotNull(lista.buscar(30));
        assertNull(lista.buscar(999));
    }
}
