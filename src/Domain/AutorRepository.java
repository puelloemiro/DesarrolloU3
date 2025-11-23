/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package Domain;

import java.util.List;

public interface AutorRepository {
    void crear(Autor autor);
    List<Autor> listar();
    Autor buscar(int id);
    void eliminar(int id);
}
