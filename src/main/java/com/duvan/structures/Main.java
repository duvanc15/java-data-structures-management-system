package com.duvan.structures;

import javax.swing.SwingUtilities;

/**
 * Punto de entrada del programa. Arranca la interfaz gráfica (Aplicacion)
 * dentro del hilo de eventos de Swing, como recomienda la documentación
 * de Swing para evitar problemas de concurrencia con la UI.
 */
public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Aplicacion().setVisible(true));
    }
}
