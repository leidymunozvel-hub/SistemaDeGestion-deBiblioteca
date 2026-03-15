package servicio;

import java.util.ArrayList;
import modelo.Libro;
import interfaces.OperacionesBiblioteca;
import java.io.FileWriter;
import java.io.IOException;

public class BibliotecaService implements OperacionesBiblioteca {

    private ArrayList<Libro> libros = new ArrayList<>();

    @Override
    public void agregarLibro(Libro libro) {
        libros.add(libro);
    }

    @Override
    public void mostrarLibros() {

        for (Libro l : libros) {
            System.out.println(l.getTitulo());
        }

    }

    public ArrayList<Libro> getLibros(){
        return libros;
    }

    public void guardarLibros() {

        try {

            FileWriter archivo = new FileWriter("libros.txt");

            for (Libro l : libros) {
                archivo.write(l.getTitulo() + "\n");
            }

            archivo.close();

            System.out.println("Libros guardados en archivo");

        } catch (IOException e) {

            System.out.println("Error al guardar archivo");

        }

    }

}