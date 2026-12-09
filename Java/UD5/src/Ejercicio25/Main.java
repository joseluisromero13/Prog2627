/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ejercicio25;

/**
 *
 * @author 04_1DAW
 */
public class Main {
    public static void main(String[] args) {
        Persona p1 = new Persona("Juanma", 23);
        Persona p2 = new Persona("Pepa", -45);
        
        p1.getNombre();
        p1.getEdad();   
        
        p2.getNombre();
        p2.getEdad();
        p2.setEdad(89);
    }
}
