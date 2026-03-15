package vista;

import javax.swing.*;

public class LoginVentana extends JFrame {

    JTextField txtUsuario;
    JPasswordField txtPassword;

    public LoginVentana(){

        setTitle("Login Biblioteca");
        setSize(300,200);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel lblUsuario = new JLabel("Usuario:");
        lblUsuario.setBounds(30,30,80,25);
        add(lblUsuario);

        txtUsuario = new JTextField();
        txtUsuario.setBounds(110,30,120,25);
        add(txtUsuario);

        JLabel lblPassword = new JLabel("Password:");
        lblPassword.setBounds(30,70,80,25);
        add(lblPassword);

        txtPassword = new JPasswordField();
        txtPassword.setBounds(110,70,120,25);
        add(txtPassword);

        JButton btnLogin = new JButton("Ingresar");
        btnLogin.setBounds(90,110,100,30);
        add(btnLogin);

        btnLogin.addActionListener(e -> login());

    }

    private void login(){

        String usuario = txtUsuario.getText();
        String password = new String(txtPassword.getPassword());

        if(usuario.equals("admin") && password.equals("1234")){

            JOptionPane.showMessageDialog(this,"Bienvenido");

            new MenuVentana().setVisible(true);

            dispose();

        }else{

            JOptionPane.showMessageDialog(this,"Usuario o contraseña incorrectos");

        }

    }

}