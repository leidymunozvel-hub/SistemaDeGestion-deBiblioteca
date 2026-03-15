package vista;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import main.Main;
import modelo.Libro;

public class InventarioVentana extends JFrame {

    JTable tablaLibros;
    DefaultTableModel modeloTabla;

    JTextField txtTitulo;
    JTextField txtAutor;

    public InventarioVentana(){

        setTitle("Inventario de Libros");
        setSize(500,350);
        setLayout(null);

        String[] columnas = {"Codigo","Titulo","Autor","Estado","Fecha devolucion"};

        modeloTabla = new DefaultTableModel(null,columnas);

        tablaLibros = new JTable(modeloTabla);

        JScrollPane scroll = new JScrollPane(tablaLibros);
        scroll.setBounds(20,20,450,150);
        add(scroll);

        JButton btnMostrar = new JButton("Mostrar Libros");
        btnMostrar.setBounds(170,180,150,30);
        add(btnMostrar);

        btnMostrar.addActionListener(e -> mostrarLibros());

        JLabel lblTitulo = new JLabel("Titulo:");
        lblTitulo.setBounds(20,230,60,25);
        add(lblTitulo);

        txtTitulo = new JTextField();
        txtTitulo.setBounds(80,230,120,25);
        add(txtTitulo);

        JLabel lblAutor = new JLabel("Autor:");
        lblAutor.setBounds(210,230,60,25);
        add(lblAutor);

        txtAutor = new JTextField();
        txtAutor.setBounds(260,230,150,25);
        add(txtAutor);

        JButton btnAgregar = new JButton("Agregar Libro");
        btnAgregar.setBounds(170,270,150,30);
        add(btnAgregar);

        btnAgregar.addActionListener(e -> agregarLibro());

    }

    private void mostrarLibros(){

        modeloTabla.setRowCount(0);

        for(Libro l : Main.biblioteca.getLibros()){

            String codigo = String.format("%03d", l.getId());

            String estado;
            String fechaDev = "";

            if(l.isDisponible()){
                estado = "Libro Disponible";
            }else{
                estado = "Libro NO disponible";
                fechaDev = l.getFechaDevolucion();
            }

            Object[] fila = {
                    codigo,
                    l.getTitulo(),
                    l.getAutor(),
                    estado,
                    fechaDev
            };

            modeloTabla.addRow(fila);

        }

    }

    private void agregarLibro(){

        String titulo = txtTitulo.getText();
        String autor = txtAutor.getText();

        int codigo = Main.biblioteca.getLibros().size() + 1;

        Libro libro = new Libro(codigo,titulo,autor);

        Main.biblioteca.agregarLibro(libro);

        JOptionPane.showMessageDialog(this,"Libro agregado");

    }

}
