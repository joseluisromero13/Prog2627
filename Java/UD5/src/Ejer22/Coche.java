/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ejer22;

/**
 *
 * @author 04_1DAW
 */
public class Coche {
    String marca;
    String modelo;
    int velocidad;
    
    
    
    void mostrar(){
        System.out.println("Marca  " + marca);
        System.out.println("Modelo  "  + modelo);
        System.out.println("Velocidad  " + velocidad);
    }
    
    
    public Coche(){
        this.marca = "Desconocida";
        this.modelo = "Sin modelo";
    }
    
    public Coche(String marca, String modelo){
        this.marca = marca;
        this.modelo = modelo;
    }
}
