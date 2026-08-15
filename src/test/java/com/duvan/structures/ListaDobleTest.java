package com.duvan.structures;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ListaDobleTest {

    @Test
    void listaVaciaMuestraMensajeEnAmbosSentidos() {
        ListaDoble lista = new ListaDoble();
        assertEquals("Lista vacía", lista.mostrar());
        assertEquals("Lista vacía", lista.mostrarInverso());
    }

    @Test
    void mostrarInversoRecorreAlReves() {
        ListaDoble lista = new ListaDoble();
        lista.agregar(new Registro(1, "Uno"));
        lista.agregar(new Registro(2, "Dos"));
        lista.agregar(new Registro(3, "Tres"));

        String inverso = lista.mostrarInverso();
        int posTres = inverso.indexOf("Tres");
        int posDos = inverso.indexOf("Dos");
        int posUno = inverso.indexOf("Uno");

        assertTrue(posTres < posDos);
        assertTrue(posDos < posUno);
    }

    @Test
    void eliminarElUnicoElementoDejaLaListaVacia() {
        ListaDoble lista = new ListaDoble();
        lista.agregar(new Registro(1, "Solo"));
        assertTrue(lista.eliminar(1));
        assertEquals("Lista vacía", lista.mostrar());
        assertEquals("Lista vacía", lista.mostrarInverso());
    }

    @Test
    void eliminarLaColaActualizaElEnlaceDoble() {
        ListaDoble lista = new ListaDoble();
        lista.agregar(new Registro(1, "Uno"));
        lista.agregar(new Registro(2, "Dos"));

        assertTrue(lista.eliminar(2));
        // Tras eliminar la cola, mostrarInverso debe seguir funcionando
        // partiendo del nuevo ultimo nodo (el 1).
        assertTrue(lista.mostrarInverso().contains("Uno"));
        assertFalse(lista.mostrarInverso().contains("Dos"));
    }

    @Test
    void buscarFuncionaIgualQueEnListaSimple() {
        ListaDoble lista = new ListaDoble();
        lista.agregar(new Registro(50, "Switch"));
        assertNotNull(lista.buscar(50));
        assertNull(lista.buscar(99));
    }
}
