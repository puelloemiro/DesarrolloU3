package Adapters;

import Application.AutorService;
import Domain.Autor;
import java.util.Scanner;

public class FlujoAutores {

    private final AutorService service;
    private final Scanner sc = new Scanner(System.in);

    public FlujoAutores(AutorService service) {
        this.service = service;
    }

    public void iniciarFlujo() {

        while (true) {
            System.out.println("===== FLUJO AUTORES =====");
            System.out.println("1. Crear Autor");
            System.out.println("2. Listar Autores");
            System.out.println("3. Buscar Autor por ID");
            System.out.println("4. Eliminar Autor");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opción: ");

            int op = sc.nextInt();
            sc.nextLine();

            switch (op) {
                case 1 -> crear();
                case 2 -> listar();
                case 3 -> buscar();
                case 4 -> eliminar();
                case 0 -> { return; }
                default -> System.out.println("Opción inválida");
            }
        }
    }

    private void crear() {
        System.out.print("ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Nombre: ");
        String nombre = sc.nextLine();

        System.out.print("Apellido: ");
        String apellido = sc.nextLine();

        System.out.print("Email: ");
        String email = sc.nextLine();

        service.crearAutor(new Autor(id, nombre, apellido, email));
        System.out.println("Autor creado.\n");
    }

    private void listar() {
        service.listarAutores().forEach(
            a -> System.out.println(
                a.getId() + " - " + a.getNombre() + " " + a.getApellido() + " - " + a.getEmail()
            )
        );
        System.out.println();
    }

    private void buscar() {
        System.out.print("ID a buscar: ");
        int id = sc.nextInt();
        sc.nextLine();

        Autor a = service.buscarAutor(id);

        if (a != null)
            System.out.println(
                a.getId() + " - " + a.getNombre() + " " + a.getApellido() + " - " + a.getEmail()
            );
        else
            System.out.println("No encontrado");

        System.out.println();
    }

    private void eliminar() {
        System.out.print("ID a eliminar: ");
        int id = sc.nextInt();
        sc.nextLine();

        service.eliminarAutor(id);
        System.out.println("Eliminado\n");
    }
}
