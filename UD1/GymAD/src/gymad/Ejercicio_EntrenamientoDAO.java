/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gymad;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
public class Ejercicio_EntrenamientoDAO {
    public void create(Connection conn, Ejercicio_Entrenamiento e) { //id es el del entrenamiento
        String sql = "INSERT INTO ejercicio_entrenamiento (id, ejercicio, serie, repeticiones) VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, e.getEntrenamiento().id);
            ps.setInt(2, e.getEjercicio().id);
            ps.setString(3, e.getSerie());
            ps.setString(4, e.getRepeticiones());
            ps.executeUpdate();
           
            System.out.println("Entrenador insertado correctamente");
        } catch (SQLException ex) {
            System.out.println(ex);
        }
    }
    
}
