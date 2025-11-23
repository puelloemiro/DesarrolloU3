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

public class AutorRepositoryPostgres implements AutorRepository {

    private final String url = "jdbc:postgresql://localhost:5432/tuBD";
    private final String user = "postgres";
    private final String password = "tuClave";

    @Override
    public void crear(Autor autor) {
        String sql = "INSERT INTO autores (id, nombre, apellido, email) VALUES (?, ?, ?, ?)";

        try (Connection conn = DriverManager.getConnection(url, user, password);
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, autor.getId());
            stmt.setString(2, autor.getNombre());
            stmt.setString(3, autor.getApellido());
            stmt.setString(4, autor.getEmail());
            stmt.executeUpdate();

        } catch (Exception e) {
            System.out.println("Error al crear autor: " + e.getMessage());
        }
    }

    @Override
    public List<Autor> listar() {
        List<Autor> autores = new ArrayList<>();
        String sql = "SELECT * FROM autores";

        try (Connection conn = DriverManager.getConnection(url, user, password);
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                autores.add(new Autor(
                    rs.getInt("id"),
                    rs.getString("nombre"),
                    rs.getString("apellido"),
                    rs.getString("email")
                ));
            }

        } catch (Exception e) {
            System.out.println("Error al listar: " + e.getMessage());
        }

        return autores;
    }

    @Override
    public Autor buscar(int id) {
        String sql = "SELECT * FROM autores WHERE id = ?";
        Autor autor = null;

        try (Connection conn = DriverManager.getConnection(url, user, password);
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                autor = new Autor(
                    rs.getInt("id"),
                    rs.getString("nombre"),
                    rs.getString("apellido"),
                    rs.getString("email")
                );
            }

        } catch (Exception e) {
            System.out.println("Error al buscar: " + e.getMessage());
        }

        return autor;
    }

    @Override
    public void eliminar(int id) {
        String sql = "DELETE FROM autores WHERE id = ?";

        try (Connection conn = DriverManager.getConnection(url, user, password);
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            stmt.executeUpdate();

        } catch (Exception e) {
            System.out.println("Error al eliminar: " + e.getMessage());
        }
    }
}
