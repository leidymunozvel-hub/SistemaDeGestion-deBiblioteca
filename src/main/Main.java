package main;

import vista.LoginVentana;
import servicio.BibliotecaService;

public class Main {

    public static BibliotecaService biblioteca = new BibliotecaService();

    public static void main(String[] args) {

        LoginVentana ventana = new LoginVentana();
        ventana.setVisible(true);

    }

}
