/*
 * TRABAJO PRÁCTICO 3: Introducción a la Programación Orientada a Objetos
 * Tecnicatura Universitaria en Programación
 * 
 * Clase Estudiante - Ejercicio 1: Registro de Estudiantes
 */
package tppoo;

/**
 * Clase que representa a un estudiante con sus datos básicos y calificaciones
 * @author code
 */
public class Estudiante {
    private String nombre;
    private String apellido;
    private String curso;
    private double calificacion;
    
    public Estudiante(String nombre, String apellido, String curso, double calificacion) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.curso = curso;
        this.calificacion = calificacion;
    }
    
    public void mostrarInfo() {
        System.out.println("-- INFO DEL ESTUDIANTE --");
        System.out.println("Nombre: " + nombre + " " + apellido);
        System.out.println("Curso: " + curso);
        System.out.println("Calificacion: " + calificacion);
        System.out.println("--------------------------------------");
    }
    
    // Método para subir calificación
    public void subirCalificacion(double puntos) {
        calificacion += puntos;
        if (calificacion > 10) {
            calificacion = 10;
        }
        System.out.println("Calificacion aumentada en " + puntos + " puntos. Nueva calificacion: " + calificacion);
    }
    
    public void bajarCalificacion(double puntos) {
        calificacion -= puntos;
        if (calificacion < 0) {
            calificacion = 0;
        }
        System.out.println("Calificacion disminuida en " + puntos + " puntos. Nueva calificacion: " + calificacion);
    }
   
    public String getNombre() {
        return nombre;
    }
    
    public String getApellido() {
        return apellido;
    }
    
    public String getCurso() {
        return curso;
    }
    
    public double getCalificacion() {
        return calificacion;
    }
}
