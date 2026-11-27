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

public class EjercicioDAO {
    //Las series y repeticiones dependen del entrenamiento entonces estan en la tabla de relacion ejercicio_entrenamiento (?)
    
    public void create(Connection conn, Ejercicio e){
        String sql = "INSERT INTO ejercicio (nombre, grupoMuscular) VALUES (?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, e.getNombre());
            ps.setString(2, e.getGrupoMuscular());
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    e.setId(rs.getInt(1));
                }
            }
            System.out.println("Ejercicio insertado correctamente");
        } catch (SQLException ex) {
            System.out.println(ex);
        }
    }
    
}
