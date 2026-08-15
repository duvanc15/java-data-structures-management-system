package com.duvan.structures;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ArbolBinarioBusquedaTest {

    @Test
    void arbolNuevoEstaVacio() {
        ArbolBinarioBusqueda arbol = new ArbolBinarioBusqueda();
        assertTrue(arbol.estaVacio());
        assertEquals("Árbol vacío", arbol.inorden());
    }

    @Test
    void inordenDevuelveLosIdsOrdenados() {
        ArbolBinarioBusqueda arbol = new ArbolBinarioBusqueda();
        arbol.insertar(new Registro(50, "Raíz"));
        arbol.insertar(new Registro(30, "Izquierda"));
        arbol.insertar(new Registro(70, "Derecha"));
        arbol.insertar(new Registro(10, "Más izquierda"));

        String inorden = arbol.inorden();
        int pos10 = inorden.indexOf("10 -");
        int pos30 = inorden.indexOf("30 -");
        int pos50 = inorden.indexOf("50 -");
        int pos70 = inorden.indexOf("70 -");

        assertTrue(pos10 < pos30);
        assertTrue(pos30 < pos50);
        assertTrue(pos50 < pos70);
    }

    @Test
    void preordenEmpiezaPorLaRaiz() {
        ArbolBinarioBusqueda arbol = new ArbolBinarioBusqueda();
        arbol.insertar(new Registro(50, "Raíz"));
        arbol.insertar(new Registro(30, "Izquierda"));
        arbol.insertar(new Registro(70, "Derecha"));

        assertTrue(arbol.preorden().startsWith("50 -"));
    }

    @Test
    void postordenTerminaEnLaRaiz() {
        ArbolBinarioBusqueda arbol = new ArbolBinarioBusqueda();
        arbol.insertar(new Registro(50, "Raíz"));
        arbol.insertar(new Registro(30, "Izquierda"));
        arbol.insertar(new Registro(70, "Derecha"));

        String[] lineas = arbol.postorden().trim().split("\n");
        assertTrue(lineas[lineas.length - 1].startsWith("50 -"));
    }

    @Test
    void buscarEncuentraUnIdExistente() {
        ArbolBinarioBusqueda arbol = new ArbolBinarioBusqueda();
        arbol.insertar(new Registro(50, "Raíz"));
        arbol.insertar(new Registro(30, "Izquierda"));

        Registro encontrado = arbol.buscar(30);
        assertNotNull(encontrado);
        assertEquals("Izquierda", encontrado.descripcion());
    }

    @Test
    void buscarUnIdQueNoExisteDevuelveNull() {
        ArbolBinarioBusqueda arbol = new ArbolBinarioBusqueda();
        arbol.insertar(new Registro(50, "Raíz"));
        assertNull(arbol.buscar(999));
    }

    @Test
    void idsDuplicadosNoAlteranLaEstructura() {
        // La implementación no reemplaza cuando el id ya existe; solo
        // hace nada. Este test documenta ese comportamiento a propósito.
        ArbolBinarioBusqueda arbol = new ArbolBinarioBusqueda();
        arbol.insertar(new Registro(50, "Original"));
        arbol.insertar(new Registro(50, "Duplicado"));

        assertEquals("Original", arbol.buscar(50).descripcion());
    }

    @Test
    void alturaDeUnSoloNodoEsCero() {
        ArbolBinarioBusqueda arbol = new ArbolBinarioBusqueda();
        arbol.insertar(new Registro(1, "Raíz"));
        assertEquals(0, arbol.altura());
    }

    @Test
    void alturaCreceConCadaNivel() {
        ArbolBinarioBusqueda arbol = new ArbolBinarioBusqueda();
        arbol.insertar(new Registro(50, "Raíz"));
        arbol.insertar(new Registro(30, "Nivel 1"));
        arbol.insertar(new Registro(10, "Nivel 2"));

        assertEquals(2, arbol.altura());
    }
}
