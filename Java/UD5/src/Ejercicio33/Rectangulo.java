/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ejercicio33;

/**
 *
 * @author José Luis
 */
public class Rectangulo {
    // Atributos privados
    private double base;
    private double altura;

    // Constructor que inicializa ambos atributos
    public Rectangulo(double base, double altura) {
        this.base = base;
        this.altura = altura;
    }

    // Método de instancia: usa los atributos del objeto actual
    public double calcularArea() {
        return this.base * this.altura;
    }

    // Método de instancia: perímetro = 2 * (base + altura)
    public double calcularPerimetro() {
        return 2 * (this.base + this.altura);
    }

    // Método estático sobrecargado: calcula el área sin necesitar un objeto
    public static double calcularArea(double base, double altura) {
        return base * altura;
    }
}
