/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author 04_1DAW
 */
public class Alumno {
    private String nombre;
    private double nota;
    
    
    
    public Alumno(String nombre, double nota){
        this.nombre = nombre;
        this.nota = nota;
    }
    
    public String getNombre(){
        return nombre;
    }
    
    public double getNota(){
        return nota;
    }
    
    public void mostrarInformacion(){
        System.out.println("Nombre: " + nombre);
        System.out.println("Nota: " + nota);
    }
}
