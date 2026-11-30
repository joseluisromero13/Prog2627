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
public class Ejercicio2 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        System.out.println("Escribe una frase: ");
        String frase = entrada.nextLine();
        
        System.out.println("Escribe otra frase para comparar: ");
        String frase2 = entrada.nextLine();
        
        System.out.println("Escribe una palabra: ");
        String palabra = entrada.nextLine();
        
        System.out.println("Escribe una palabrapara saber si empieza por ella: ");
        String palabra2 = entrada.nextLine();
        
        String minusculas = frase.toLowerCase();
        //SALIDA
        System.out.println("Primer carcater: " + frase.charAt(0) + 
                " ultimo carcater: " + frase.charAt(frase.length() -  1 ));
        
        System.out.println("MAYUSCULAS: " + frase.toUpperCase());
        System.out.println("minusculas:: " + minusculas);    
        
        System.out.println("Contiene la palabra " + palabra.toLowerCase() + " ?: " + 
                minusculas.contains(palabra));
        System.out.println("Empieza por:" + palabra2.toLowerCase() + " ? " + 
                minusculas.startsWith(palabra2));
        System.out.println("La frase: " + frase + " y la frase:" + frase2 + 
                " son iguales? " + minusculas.toLowerCase().equals(frase2.toLowerCase()));
        
    }
}
