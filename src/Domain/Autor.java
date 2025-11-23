package Domain;

public class Autor {

    private int id;
    private String nombre;
    private String apellido;
    private String email;

public Autor(int id, String nombre, String apellido, String email) {
        this.id = id;
        this.nombre = nombre;
        this.apellido = apellido;
        this.email = email;
    }

    public Autor(int id, String nombre) {
        this.id = id;
        this.nombre = nombre;
        this.apellido = ""; 
        this.email = "";    
    }

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public String getEmail() {
        return email;
    }

    @Override
    public String toString() {
        return id + " - " + nombre + " " + apellido + " (" + email + ")";
    }
}
