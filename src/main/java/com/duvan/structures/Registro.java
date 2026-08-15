package com.duvan.structures;

/**
 * Unidad de datos que se guarda en todas las estructuras del proyecto:
 * un identificador numérico (usado para ordenar en el árbol) y una
 * descripción de texto.
 *
 * Es un record porque no necesita más que guardar estos dos valores
 * de forma inmutable; el compilador genera automáticamente el
 * constructor, los getters (id(), descripcion()), equals() y
 * hashCode(). Solo se sobreescribe toString() para el formato de
 * salida que usa la interfaz.
 */
public record Registro(int id, String descripcion) {

    /** Valida al construir: la descripción no puede quedar vacía o nula. */
    public Registro {
        if (descripcion == null || descripcion.isBlank()) {
            throw new IllegalArgumentException("La descripción no puede estar vacía.");
        }
    }

    @Override
    public String toString() {
        return id + " - " + descripcion;
    }
}
