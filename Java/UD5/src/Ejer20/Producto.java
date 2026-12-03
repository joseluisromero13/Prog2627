/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ejer20;

/**
 *
 * @author 04_1DAW
 */
public class Producto {
    String nombre;
    double precio;
    int stock;
    
    
    
    void mostrar(){
        System.out.println("Nombre " + nombre);
        System.out.println("Precio " + precio);
        System.out.println("Stock " + stock);
}
    
    
    public Producto(){
        
    }
    
    public Producto(String nombre, double precio, int stock){
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
    }
}
