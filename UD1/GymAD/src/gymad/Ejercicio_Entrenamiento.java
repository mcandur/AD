/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gymad;

/**
 *
 * @author 2DAM
 */
public class Ejercicio_Entrenamiento {
    Entrenamiento entrenamiento;
    Ejercicio ejercicio;
    String serie;
    String repeticiones;

    public Ejercicio_Entrenamiento(Entrenamiento entrenamiento, Ejercicio ejercicio, String serie, String repeticiones) {
        this.entrenamiento = entrenamiento;
        this.ejercicio = ejercicio;
        this.serie = serie;
        this.repeticiones = repeticiones;
    }

    public Entrenamiento getEntrenamiento() {
        return entrenamiento;
    }

    public Ejercicio getEjercicio() {
        return ejercicio;
    }

    public String getSerie() {
        return serie;
    }

    public String getRepeticiones() {
        return repeticiones;
    }

    public void setEntrenamiento(Entrenamiento entrenamiento) {
        this.entrenamiento = entrenamiento;
    }

    public void setEjercicio(Ejercicio ejercicio) {
        this.ejercicio = ejercicio;
    }

    public void setSerie(String serie) {
        this.serie = serie;
    }

    public void setRepeticiones(String repeticiones) {
        this.repeticiones = repeticiones;
    }

   
    
    
    
}
