package vista;

import javax.swing.*;

public class MenuVentana extends JFrame {

    public MenuVentana(){

        setTitle("Sistema Biblioteca");
        setSize(400,300);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JButton btnInventario = new JButton("Inventario de libros");
        btnInventario.setBounds(100,50,200,30);
        add(btnInventario);

        JButton btnPrestamo = new JButton("Registrar prestamo");
        btnPrestamo.setBounds(100,100,200,30);
        add(btnPrestamo);

        JButton btnLista = new JButton("Lista de prestamos");
        btnLista.setBounds(100,150,200,30);
        add(btnLista);

        btnInventario.addActionListener(e -> new InventarioVentana().setVisible(true));

        btnPrestamo.addActionListener(e -> new PrestamoVentana().setVisible(true));

        btnLista.addActionListener(e -> new ListaPrestamosVentana().setVisible(true));

    }

}