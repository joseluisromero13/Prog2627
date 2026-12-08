/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ejercicio26;

/**
 *
 * @author 04_1DAW
 */
public class Main {
    public static void main(String[] args) {
        // Crear tres productos
        Producto prod1 = new Producto("Teclado", 59.99, 10);
        Producto prod2 = new Producto("Ratón", 24.50, 15);
        Producto prod3 = new Producto("Monitor", 149.00, 5);

        prod1.setPrecio(64.99);
        prod1.setStock(8);

        prod2.setPrecio(-10.0);

        
        System.out.println(prod1.getNombre() + " Valor de stock: " + prod1.calcularValorStock() + " €");
        System.out.println(prod2.getNombre() + " Valor de stock: " + prod2.calcularValorStock() + " €");
        System.out.println(prod3.getNombre() + " Valor de stock: " + prod3.calcularValorStock() + " €");
    }
}