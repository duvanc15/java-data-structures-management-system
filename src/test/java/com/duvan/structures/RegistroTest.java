package com.duvan.structures;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class RegistroTest {

    @Test
    void creaUnRegistroValido() {
        Registro r = new Registro(1, "Servidor");
        assertEquals(1, r.id());
        assertEquals("Servidor", r.descripcion());
    }

    @Test
    void rechazaDescripcionVacia() {
        assertThrows(IllegalArgumentException.class, () -> new Registro(1, ""));
    }

    @Test
    void rechazaDescripcionSoloConEspacios() {
        assertThrows(IllegalArgumentException.class, () -> new Registro(1, "   "));
    }

    @Test
    void rechazaDescripcionNula() {
        assertThrows(IllegalArgumentException.class, () -> new Registro(1, null));
    }

    @Test
    void toStringTieneElFormatoEsperado() {
        Registro r = new Registro(101, "Servidor principal");
        assertEquals("101 - Servidor principal", r.toString());
    }
}
