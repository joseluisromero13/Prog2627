/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package examen4;
import java.util.Scanner;
/**
 *
 * @author 04_1DAW
 */
public class Ejercicio4 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        boolean comprueba = false;
        for (int i = 0; i < 5; i++){
        System.out.println("Escribe una palabra: ");
        String palabra = entrada.nextLine();
        
        System.out.println("La palabra cumple el patrón?; " + palabra.matches("[a-z]{3,8}"));
           
        }
        
        
    }
}
