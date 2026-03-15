package vista;

import javax.swing.*;
import main.Main;
import modelo.Libro;

public class PrestamoVentana extends JFrame {

    JTextField txtLibro;
    JTextField txtNombreLibro;
    JTextField txtFechaPrestamo;
    JTextField txtFechaEntrega;

    public PrestamoVentana(){

        setTitle("Registrar Prestamo");
        setSize(400,320);
        setLayout(null);

        JLabel lblLibro = new JLabel("Codigo Libro:");
        lblLibro.setBounds(30,40,120,25);
        add(lblLibro);

        txtLibro = new JTextField();
        txtLibro.setBounds(150,40,180,25);
        add(txtLibro);

        JLabel lblNombre = new JLabel("Nombre libro:");
        lblNombre.setBounds(30,70,120,25);
        add(lblNombre);

        txtNombreLibro = new JTextField();
        txtNombreLibro.setBounds(150,70,180,25);
        txtNombreLibro.setEditable(false);
        add(txtNombreLibro);

        JLabel lblFechaPrestamo = new JLabel("Fecha prestamo:");
        lblFechaPrestamo.setBounds(30,110,120,25);
        add(lblFechaPrestamo);

        txtFechaPrestamo = new JTextField();
        txtFechaPrestamo.setBounds(150,110,180,25);
        add(txtFechaPrestamo);

        JLabel lblFechaEntrega = new JLabel("Fecha entrega:");
        lblFechaEntrega.setBounds(30,150,120,25);
        add(lblFechaEntrega);

        txtFechaEntrega = new JTextField();
        txtFechaEntrega.setBounds(150,150,180,25);
        add(txtFechaEntrega);

        JButton btnGuardar = new JButton("Registrar");
        btnGuardar.setBounds(130,200,120,30);
        add(btnGuardar);

        txtLibro.addActionListener(e -> buscarLibro());

        btnGuardar.addActionListener(e -> registrarPrestamo());

    }

    private void buscarLibro(){

        int codigo = Integer.parseInt(txtLibro.getText());

        for(Libro l : Main.biblioteca.getLibros()){

            if(l.getId() == codigo){

                txtNombreLibro.setText(l.getTitulo());
                return;

            }

        }

        txtNombreLibro.setText("No encontrado");

    }

    private void registrarPrestamo(){

        int codigo = Integer.parseInt(txtLibro.getText());

        String fechaPrestamo = txtFechaPrestamo.getText();
        String fechaEntrega = txtFechaEntrega.getText();

        for(Libro l : Main.biblioteca.getLibros()){

            if(l.getId() == codigo){

                if(l.isDisponible()){

                    l.prestar(fechaPrestamo,fechaEntrega);

                    JOptionPane.showMessageDialog(this,"Prestamo registrado");

                }else{

                    JOptionPane.showMessageDialog(this,"El libro ya está prestado");

                }

                return;
            }

        }

        JOptionPane.showMessageDialog(this,"Codigo de libro no encontrado");

    }

}
