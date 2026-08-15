package com.duvan.structures;

import javax.swing.*;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.awt.*;
import java.io.*;
import java.nio.file.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Ventana principal (Swing). Mantiene la lista de registros cargados
 * y, con cada botón, construye la estructura de datos correspondiente
 * desde cero a partir de esos registros y muestra el resultado.
 *
 * No guarda las estructuras entre clics: cada botón crea una
 * instancia nueva (por ejemplo "new ListaSimple()") y la llena con
 * los registros actuales. Es una decisión simple a propósito, para
 * que cada operación sea independiente y fácil de seguir.
 */
public class Aplicacion extends JFrame {
    private final List<Registro> registros = new ArrayList<>();
    private final JTextArea salida = new JTextArea();
    private final DefaultListModel<String> modelo = new DefaultListModel<>();
    private final JList<String> lista = new JList<>(modelo);

    public Aplicacion() {
        setTitle("Java Data Structures Management System");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(900, 600);
        setLocationRelativeTo(null);
        construirUI();
        cargarDatosDemo();
    }

    private void construirUI() {
        JPanel barra = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton cargar = new JButton("Cargar CSV");
        JButton arreglo = new JButton("Arreglos");
        JButton matriz = new JButton("Matriz");
        JButton simple = new JButton("Lista simple");
        JButton doble = new JButton("Lista doble");
        JButton circular = new JButton("Lista circular");
        JButton arbol = new JButton("Árbol + recorridos");
        JButton limpiar = new JButton("Limpiar");

        barra.add(cargar); barra.add(arreglo); barra.add(matriz);
        barra.add(simple); barra.add(doble); barra.add(circular); barra.add(arbol); barra.add(limpiar);

        salida.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 14));
        salida.setEditable(false);
        lista.setBorder(BorderFactory.createTitledBorder("Registros"));

        add(barra, BorderLayout.NORTH);
        add(new JScrollPane(lista), BorderLayout.WEST);
        add(new JScrollPane(salida), BorderLayout.CENTER);

        cargar.addActionListener(e -> cargarCSV());
        arreglo.addActionListener(e -> mostrarArreglos());
        matriz.addActionListener(e -> mostrarMatriz());
        simple.addActionListener(e -> mostrarListaSimple());
        doble.addActionListener(e -> mostrarListaDoble());
        circular.addActionListener(e -> mostrarListaCircular());
        arbol.addActionListener(e -> mostrarArbol());
        limpiar.addActionListener(e -> salida.setText(""));
    }

    private void cargarDatosDemo() {
        registros.addAll(List.of(
                new Registro(101, "Servidor principal"),
                new Registro(205, "Router de borde"),
                new Registro(150, "Switch administrable"),
                new Registro(320, "Punto de acceso"),
                new Registro(110, "Base de datos")
        ));
        actualizarLista();
        salida.setText("Datos de demostración cargados.\nSelecciona una operación.");
    }

    private void cargarCSV() {
        JFileChooser chooser = new JFileChooser();
        chooser.setFileFilter(new FileNameExtensionFilter("Archivos CSV", "csv"));
        if (chooser.showOpenDialog(this) != JFileChooser.APPROVE_OPTION) return;
        List<Registro> nuevos = new ArrayList<>();
        List<String> errores = new ArrayList<>();

        try (BufferedReader br = Files.newBufferedReader(chooser.getSelectedFile().toPath())) {
            String linea;
            int numeroLinea = 0;
            boolean primera = true;

            while ((linea = br.readLine()) != null) {
                numeroLinea++;
                if (linea.isBlank()) continue;

                String[] p = linea.split(",", 2);
                if (primera && p[0].trim().equalsIgnoreCase("id")) { primera = false; continue; }
                primera = false;

                if (p.length != 2) {
                    errores.add("Línea " + numeroLinea + ": formato inválido, se esperaban 2 columnas.");
                    continue;
                }

                try {
                    int id = Integer.parseInt(p[0].trim());
                    nuevos.add(new Registro(id, p[1].trim()));
                } catch (NumberFormatException e) {
                    errores.add("Línea " + numeroLinea + ": el id '" + p[0].trim() + "' no es un número válido.");
                } catch (IllegalArgumentException e) {
                    errores.add("Línea " + numeroLinea + ": " + e.getMessage());
                }
            }
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "No fue posible abrir el archivo: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        registros.clear();
        registros.addAll(nuevos);
        actualizarLista();

        StringBuilder resumen = new StringBuilder("Archivo cargado: " + nuevos.size() + " registros válidos.\n");
        if (!errores.isEmpty()) {
            resumen.append("\n").append(errores.size()).append(" línea(s) con problemas:\n");
            errores.forEach(e -> resumen.append(" - ").append(e).append("\n"));
        }
        salida.setText(resumen.toString());
    }

    private void actualizarLista() {
        modelo.clear();
        registros.forEach(r -> modelo.addElement(r.toString()));
    }

    private void mostrarArreglos() {
        if (registros.isEmpty()) { salida.setText("No hay registros."); return; }
        int[] ids = registros.stream().mapToInt(Registro::id).toArray();
        String[] descripciones = registros.stream().map(Registro::descripcion).toArray(String[]::new);
        salida.setText("ARREGLO DE IDS\n" + Arrays.toString(ids) + "\n\nARREGLO DE DESCRIPCIONES\n" + Arrays.toString(descripciones));
    }

    private void mostrarMatriz() {
        StringBuilder sb = new StringBuilder("MATRIZ\nID | DESCRIPCIÓN\n-------------------------\n");
        registros.forEach(r -> sb.append(r.id()).append(" | ").append(r.descripcion()).append("\n"));
        salida.setText(sb.toString());
    }

    private void mostrarListaSimple() {
        ListaSimple l = new ListaSimple(); registros.forEach(l::agregar); salida.setText("LISTA ENLAZADA SIMPLE\n\n" + l.mostrar());
    }

    private void mostrarListaDoble() {
        ListaDoble l = new ListaDoble(); registros.forEach(l::agregar); salida.setText("LISTA DOBLEMENTE ENLAZADA\n\n" + l.mostrar());
    }

    private void mostrarListaCircular() {
        ListaCircular l = new ListaCircular(); registros.forEach(l::agregar); salida.setText("LISTA CIRCULAR\n\n" + l.mostrar());
    }

    private void mostrarArbol() {
        ArbolBinarioBusqueda arbol = new ArbolBinarioBusqueda(); registros.forEach(arbol::insertar);
        salida.setText("ÁRBOL BINARIO DE BÚSQUEDA\n\nINORDEN\n" + arbol.inorden() + "\nPREORDEN\n" + arbol.preorden() + "\nPOSTORDEN\n" + arbol.postorden());
    }
}
