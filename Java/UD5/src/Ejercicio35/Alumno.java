/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ejercicio35;

/**
 *
 * @author 04_1DAW
 */
public class Alumno {
    //Atributos, numAlumnos es un contador
    private String nombre;
    private int edad;
    private static int numeroAlumnos;
    
    
    //Contructor con dos parametros, aumenta el contador por cada alumno creado
    public Alumno(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
        numeroAlumnos++;
    } 
    
    
    //Get del contador para saber el total de alumnos
    public static int getNumeroAlumnos(){
        return numeroAlumnos;
    }
    
    public String getNombre(){
        return nombre;
    }
    
    
    
}
