/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Application;

import Domain.Autor;
import Domain.AutorRepository;
import java.util.List;

public class AutorService {

    private final AutorRepository repository;

    public AutorService(AutorRepository repository) {
        this.repository = repository;
    }

    public void crearAutor(Autor autor) {
        repository.crear(autor);
    }

    public List<Autor> listarAutores() {
        return repository.listar();
    }

    public Autor buscarAutor(int id) {
        return repository.buscar(id);
    }

    public void eliminarAutor(int id) {
        repository.eliminar(id);
    }
}
