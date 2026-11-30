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
public class Ejercicio5 {

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        System.out.println("Escribe el numero de palabras: ");
        int numeropalabras = entrada.nextInt();

        if (numeropalabras > 10) {
            System.out.println("ERROR solo puedes escribir 10 palabras maximo");
        } else {
            
            String[] palabras = new String[numeropalabras];
            int[] longitudes = new int[numeropalabras];
            int[] vocales = new int[numeropalabras];
            int contarVocales = 0;
            
            
            for (int i = 0; i < numeropalabras; i++) {
                System.out.println("Escribe la palabra: ");
                palabras[i] = entrada.next();
            }
            
            for (int i = 0; i < numeropalabras; i++) {
                longitudes[i] = palabras[i].length();
               
                //RECORRER palabra
                for (int j = 0; j < palabras[i].length(); j++){
                    if (palabras[i].charAt(j) == 'a' || palabras[i].charAt(j) == 'e' || 
                            palabras[i].charAt(j) == 'i' || palabras[i].charAt(j) == 'o' || 
                            palabras[i].charAt(j) == 'u'){
                        contarVocales++;
                        vocales[i] =  contarVocales;
                    }
                }
                
                
                contarVocales = 0;           
                
                System.out.println(palabras[i] + " longitud " + longitudes[i] + " vocales: " + vocales[i]);
            }
                
            //B
            int mayor = 0;
            int guardarnumero = 0;
            for (int i = 0; i < numeropalabras; i++) {
                if (vocales[i] > mayor){
                    guardarnumero = i;
                    
                }
                    
                System.out.println("La palabra con más vocales es: " + palabras[guardarnumero]);
            }
            
        }
    }
}
