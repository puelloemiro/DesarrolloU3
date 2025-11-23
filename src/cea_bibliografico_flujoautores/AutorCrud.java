package cea_bibliografico_flujoautores;


import Domain.Autor;
import java.util.ArrayList;
import java.util.Scanner;

public class AutorCrud {

    private ArrayList<Autor> autores;
    private Scanner sc;

    public AutorCrud() {
        autores = new ArrayList<>();
        sc = new Scanner(System.in);
    }

    public void crearAutor() {
        System.out.println("=== CREAR AUTOR ===");

        System.out.print("ID: ");
        int id = sc.nextInt();
        sc.nextLine(); 

        System.out.print("Nombre: ");
        String nombre = sc.nextLine();

        System.out.print("Apellido: ");
        String apellido = sc.nextLine();

        System.out.print("Email: ");
        String email = sc.nextLine();

        Autor a = new Autor(id, nombre, apellido, email);
        autores.add(a);

        System.out.println("Autor creado correctamente.\n");
    }

    public void listar() {
        System.out.println("=== LISTA DE AUTORES ===");
        if (autores.isEmpty()) {
            System.out.println("No hay autores.");
        } else {
            for (Autor a : autores) {
                System.out.println(a);
            }
        }
        System.out.println();
    }

    public Autor buscarPorId(int id) {
        for (Autor a : autores) {
            if (a.getId() == id) {
                return a;
            }
        }
        return null;
    }

    public void eliminar() {
        System.out.print("Ingrese el ID del autor a eliminar: ");
        int id = sc.nextInt();

        Autor encontrado = buscarPorId(id);

        if (encontrado != null) {
            autores.remove(encontrado);
            System.out.println("Autor eliminado correctamente.\n");
        } else {
            System.out.println("Autor no encontrado.\n");
        }
    }
}
