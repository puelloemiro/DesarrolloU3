/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package infraestructure;

import Domain.Autor;
import Domain.AutorRepository;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AutorRepositoryJDBC implements AutorRepository {

    private final Connection conn;

    public AutorRepositoryJDBC(Connection conn) {
        this.conn = conn;
    }

    @Override
    public void crear(Autor autor) {
        String sql = "INSERT INTO autores (id, nombre, apellido, email) VALUES (?, ?, ?, ?)";

        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, autor.getId());
            stmt.setString(2, autor.getNombre());
            stmt.setString(3, autor.getApellido());
            stmt.setString(4, autor.getEmail());
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Error al crear autor", e);
        }
    }

    @Override
    public List<Autor> listar() {
        List<Autor> lista = new ArrayList<>();
        String sql = "SELECT * FROM autores";

        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Autor a = new Autor(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getString("apellido"),
                        rs.getString("email")
                );
                lista.add(a);
            }

        } catch (SQLException e) {
            throw new RuntimeException("Error al listar autores", e);
        }

        return lista;
    }

    @Override
    public Autor buscar(int id) {
        String sql = "SELECT * FROM autores WHERE id = ?";

        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return new Autor(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getString("apellido"),
                        rs.getString("email")
                );
            }

        } catch (SQLException e) {
            throw new RuntimeException("Error al buscar autor", e);
        }

        return null;
    }

    @Override
    public void eliminar(int id) {
        String sql = "DELETE FROM autores WHERE id = ?";

        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Error al eliminar autor", e);
        }
    }
}
