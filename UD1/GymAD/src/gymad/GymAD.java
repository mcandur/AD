/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package gymad;

import java.sql.Connection;
import java.util.ArrayList;

/**
 *
 * @author 2DAM
 */
public class GymAD {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        GestorConexion gestor = new GestorConexion();
        Connection conn = gestor.conn1;
        
        //DAOS
        EntrenadorDAO entrenador = new EntrenadorDAO();
        EjercicioDAO ejercicio = new EjercicioDAO();
        EntrenamientoDAO entrenamiento = new EntrenamientoDAO();
        Ejercicio_EntrenamientoDAO tablaRelacion = new Ejercicio_EntrenamientoDAO();
       
        Entrenador e1 = new Entrenador("Laura Gomez", "laura@gym.es", "Fuerza");
        Entrenador e2 = new Entrenador("David Romero", "david@gym.es", "Hipertrofia");
        Entrenador e3 = new Entrenador("Marta Sanchez", "marta@gym.es", "Calistenia");
        
        
        //Lo siguiente esta comentado para no insertar continuamnte los mismos datos
        //entrenador.create(conn, e1);
        //entrenador.create(conn, e2);
        //entrenador.create(conn, e3);
        
        Ejercicio ej1 = new Ejercicio("Sentadilla", "grupoMuscularAlguno");
        Ejercicio ej2 = new Ejercicio("Flexiones", "grupoMuscularAlguno2");
        Ejercicio ej3 = new Ejercicio("Abdominales", "grupoMuscularAlguno3");
    
        //Lo siguiente esta comentado para no insertar continuamnte los mismos datos
        //ejercicio.create(conn, ej1);
        //ejercicio.create(conn, ej2);
        //ejercicio.create(conn, ej3);
        
        ArrayList<String> ejers = new ArrayList<>();
        ejers.add(ej1.nombre);
        ejers.add(ej2.nombre);
        Entrenamiento et1 = new Entrenamiento("Tren superior", "2026-02-14", e3, ej3);
        //Ejercicio_Entrenamiento ejen1 = new Ejercicio_Entrenamiento(et1, ej3, 4, 15);
    
        
        
    }
    
}
