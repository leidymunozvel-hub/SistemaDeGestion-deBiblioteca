package vista;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import main.Main;
import modelo.Libro;

public class ListaPrestamosVentana extends JFrame {

    JTable tablaPrestamos;
    DefaultTableModel modeloTabla;

    public ListaPrestamosVentana(){

        setTitle("Lista de Prestamos");
        setSize(500,300);
        setLayout(null);

        String[] columnas = {"Codigo","Libro","Fecha Prestamo","Fecha Devolucion"};

        modeloTabla = new DefaultTableModel(null,columnas);

        tablaPrestamos = new JTable(modeloTabla);

        JScrollPane scroll = new JScrollPane(tablaPrestamos);
        scroll.setBounds(20,20,450,180);

        add(scroll);

        JButton btnMostrar = new JButton("Mostrar prestamos");
        btnMostrar.setBounds(170,220,150,30);
        add(btnMostrar);

        btnMostrar.addActionListener(e -> mostrarPrestamos());

    }

    private void mostrarPrestamos(){

        modeloTabla.setRowCount(0);

        for(Libro l : Main.biblioteca.getLibros()){

            if(!l.isDisponible()){

                String codigo = String.format("%03d", l.getId());

                Object[] fila = {
                        codigo,
                        l.getTitulo(),
                        l.getFechaPrestamo(),
                        l.getFechaDevolucion()
                };

                modeloTabla.addRow(fila);

            }

        }

    }

}

