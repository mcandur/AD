/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gymad;

import java.util.ArrayList;

/**
 *
 * @author 2DAM
 */
public class Entrenamiento {
    int id;
    String nombre;
    String fecha;
    Entrenador entrenador;
    //Ejercicio_Entrenamiento ejercicios;
    Ejercicio ejercicio; //array (?)
    
    public Entrenamiento(int id, String nombre, String fecha, Entrenador entrenador, Ejercicio ejercicios) {
        this.id = id;
        this.nombre = nombre;
        this.fecha = fecha;
        this.entrenador = entrenador;
        this.ejercicio = ejercicios;
    }

    public Entrenamiento(String nombre, String fecha, Entrenador entrenador, Ejercicio ejercicios) {
        this.nombre = nombre;
        this.fecha = fecha;
        this.entrenador = entrenador;
        //ArrayList<String> ejercicios = new ArrayList<String>();
        this.ejercicio = ejercicios;
    }

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getFecha() {
        return fecha;
    }

    public Entrenador getEntrenador() {
        return entrenador;
    }

    public Ejercicio getEjercicios() {
        return ejercicio;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public void setEntrenador(Entrenador entrenador) {
        this.entrenador = entrenador;
    }

    public void setEjercicios(Ejercicio ejercicios) {
        this.ejercicio = ejercicios;
    }
    
    
    
}
