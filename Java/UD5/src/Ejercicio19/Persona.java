/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ejercicio19;

/**
 *
 * @author 04_1DAW
 */
public class Persona {
    //Atributos
    String nombre;
    int edad;
    
    //Metodo
    void mostrar(){
        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad + "\n");
    }
    
    public Persona() {
        
    }
    
    public Persona(String nombre, int edad){
        this.nombre = nombre;
        
        if(edad >= 0){
            this.edad = edad;
        }
        
        
    }
    
    
    
    
    
    
    
}
