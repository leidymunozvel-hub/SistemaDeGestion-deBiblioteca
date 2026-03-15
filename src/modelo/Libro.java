package modelo;

public class Libro {

    private int id;
    private String titulo;
    private String autor;
    private boolean disponible;

    private String fechaPrestamo;
    private String fechaDevolucion;

    public Libro(int id, String titulo, String autor) {
        this.id = id;
        this.titulo = titulo;
        this.autor = autor;
        this.disponible = true;
    }

    public void prestar(String fechaPrestamo, String fechaDevolucion) {

        disponible = false;
        this.fechaPrestamo = fechaPrestamo;
        this.fechaDevolucion = fechaDevolucion;

    }

    public void devolver() {

        disponible = true;
        fechaPrestamo = "";
        fechaDevolucion = "";

    }

    public int getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getAutor() {
        return autor;
    }

    public boolean isDisponible() {
        return disponible;
    }

    public String getFechaPrestamo() {
        return fechaPrestamo;
    }

    public String getFechaDevolucion() {
        return fechaDevolucion;
    }

}
