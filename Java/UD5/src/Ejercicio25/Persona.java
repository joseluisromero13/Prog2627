/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ejercicio25;

/**
 *
 * @author 04_1DAW
 */
public class Persona {
    //Atributos
    private String nombre;
    private int edad;
    
    //Constructor  con dos atributis
    public Persona(String nombre, int edad){
        this.nombre = nombre;
        this.edad = edad;
    }
    
    public String getNombre(){
        return nombre;
    }
    
    public int getEdad(){
        return edad;
    }
    
    public void setNombre(String nombre){
        this.nombre = nombre;
    }
    
    public void setEdad(int edad){
        if (edad >= 0){
            this.edad = edad;
        }  else {
            System.out.println("Error eddad invalida");
        }
        
        // this.edad = Math.abs(edad)
        
    //public void mostrarInformacio() {
    //    System.out.println("Nombre " + nombre);
    //    System.out.println("Edad " + edad);
   
      
    
    }
}
