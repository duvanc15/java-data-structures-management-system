package com.duvan.structures;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ListaSimpleTest {

    @Test
    void listaVaciaMuestraMensaje() {
        ListaSimple lista = new ListaSimple();
        assertEquals("Lista vacía", lista.mostrar());
    }

    @Test
    void agregarUnElemento() {
        ListaSimple lista = new ListaSimple();
        lista.agregar(new Registro(1, "Servidor"));
        assertEquals(1, lista.tamano());
        assertTrue(lista.mostrar().contains("Servidor"));
    }

    @Test
    void agregarMantieneElOrdenDeInsercion() {
        ListaSimple lista = new ListaSimple();
        lista.agregar(new Registro(3, "Tercero"));
        lista.agregar(new Registro(1, "Primero"));
        lista.agregar(new Registro(2, "Segundo"));

        String salida = lista.mostrar();
        int posTercero = salida.indexOf("Tercero");
        int posPrimero = salida.indexOf("Primero");
        int posSegundo = salida.indexOf("Segundo");

        assertTrue(posTercero < posPrimero);
        assertTrue(posPrimero < posSegundo);
    }

    @Test
    void buscarEncuentraElRegistroPorId() {
        ListaSimple lista = new ListaSimple();
        lista.agregar(new Registro(101, "Router"));
        Registro encontrado = lista.buscar(101);
        assertNotNull(encontrado);
        assertEquals("Router", encontrado.descripcion());
    }

    @Test
    void buscarDevuelveNullSiNoExiste() {
        ListaSimple lista = new ListaSimple();
        lista.agregar(new Registro(1, "Algo"));
        assertNull(lista.buscar(999));
    }

    @Test
    void eliminarLaCabeza() {
        ListaSimple lista = new ListaSimple();
        lista.agregar(new Registro(1, "Uno"));
        lista.agregar(new Registro(2, "Dos"));

        assertTrue(lista.eliminar(1));
        assertEquals(1, lista.tamano());
        assertNull(lista.buscar(1));
    }

    @Test
    void eliminarUnElementoDelMedio() {
        ListaSimple lista = new ListaSimple();
        lista.agregar(new Registro(1, "Uno"));
        lista.agregar(new Registro(2, "Dos"));
        lista.agregar(new Registro(3, "Tres"));

        assertTrue(lista.eliminar(2));
        assertEquals(2, lista.tamano());
        assertNull(lista.buscar(2));
        assertNotNull(lista.buscar(1));
        assertNotNull(lista.buscar(3));
    }

    @Test
    void eliminarUnIdQueNoExisteDevuelveFalse() {
        ListaSimple lista = new ListaSimple();
        lista.agregar(new Registro(1, "Uno"));
        assertFalse(lista.eliminar(999));
        assertEquals(1, lista.tamano());
    }

    @Test
    void eliminarSobreListaVaciaDevuelveFalse() {
        ListaSimple lista = new ListaSimple();
        assertFalse(lista.eliminar(1));
    }
}
