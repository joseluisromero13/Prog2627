/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ejercicio30;

/**
 *
 * @author 04_1DAW
 */
public class Calculadora {
    
    
    
    public static int sumar(int a, int b){
        
        return (a + b);
    }
    
    public static int restar(int a, int b){
        return (a-b);
    }
    
    public static int multiplicar(int a, int b){
        return (a*b);
    }
    
    public static double dividir(double a, double b){
        if (b == 0){
            System.out.println("Error");
            return -1;
        }
        else
            return (a / b);
}
}
