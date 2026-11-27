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
public class EntrenamientoDAO {
    public void create(Connection conn, Entrenamiento e) {
        String sql = "INSERT INTO entrenamiento (nombre, fecha, entrenador, ejercicios) VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, e.getNombre());
            ps.setString(2, e.getFecha());
            ps.setInt(3, e.getEntrenador().id);
            ps.setInt(4, e.getEjercicios().id);
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    e.setId(rs.getInt(1));
                }
            }
            System.out.println("Entrenador insertado correctamente");
        } catch (SQLException ex) {
            System.out.println(ex);
        }
    }
    
}
