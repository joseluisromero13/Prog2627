/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ejercicio35;

/**
 *
 * @author 04_1DAW
 */
public class main {
    public static void main(String[] args) {
        Alumno a1 = new Alumno("Juanito", 23);
        Alumno a2 = new Alumno("Ana", 20);
        Alumno a3 = new Alumno("Luis", 13);
        Alumno a4 = new Alumno("Sandra", 34);
        
        System.out.println("Nombre: " + a1.getNombre());
        System.out.println("Nombre: " + a2.getNombre());
        System.out.println("Nombre: " + a3.getNombre());
        System.out.println("Nombre: " + a4.getNombre());
        
        
        System.out.println("Total alumnos: " + Alumno.getNumeroAlumnos());
    }
}
