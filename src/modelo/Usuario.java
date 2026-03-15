package modelo;

public class Usuario extends Persona {

    private String correo;

    public Usuario(int id, String nombre, String correo) {
        super(id, nombre);
        this.correo = correo;
    }

    @Override
    public void mostrarDatos() {
        System.out.println("Usuario: " + nombre + " - " + correo);
    }
}