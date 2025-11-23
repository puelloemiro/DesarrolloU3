/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package infraestructure;

import java.sql.Connection;
import java.sql.DriverManager;

public class DatabaseConfig {

    public static Connection getConnection() {
        try {
            return DriverManager.getConnection(
    "jdbc:postgresql://localhost:5433/DesarrolloU3",
    "postgres",
    "54321"
);
        } catch (Exception e) {
            throw new RuntimeException("Error en la conexión a PostgreSQL", e);
        }
    }
}
