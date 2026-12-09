/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ejercicio33;

/**
 *
 * @author José Luis
 */
public class main {
    public static void main(String[] args) {
        Rectangulo r1 = new Rectangulo(5.0, 3.0);
        Rectangulo r2 = new Rectangulo(8.5, 4.2);

        System.out.println("Rectángulo 1 Área: " + r1.calcularArea() + " Perímetro: " + r1.calcularPerimetro());
        System.out.println("Rectángulo 2 Área: " + r2.calcularArea() + " Perímetro: " + r2.calcularPerimetro());

        double areaDirecta = Rectangulo.calcularArea(10.0, 2.5);
        System.out.println("Rectángulo (método estático) -> Área: " + areaDirecta);
    }
}
