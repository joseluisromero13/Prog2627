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
public class Ejercicio3 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        double[][] temperaturas = new double[3][4];
        double media = 0;
        double maxima = 0;
        int localidad = 0;
        int dia = 0;
        
        double suma = 0;
        for (int i = 0; i < temperaturas.length; i++){
            for (int j = 0; j < temperaturas[i].length; j++){
                System.out.println("Escribe la temperatura:");
                temperaturas[i][j] = entrada.nextDouble();
            }
        }
        
        System.out.println("======================");
        for (int i = 0; i < temperaturas.length; i++){
            for (int j = 0; j < temperaturas[i].length; j++){
                System.out.println(temperaturas[i][j]);
                
                if (temperaturas[i][j] > maxima){
                maxima = temperaturas[i][j];
                localidad = i;
                dia = j;
                }
                
                suma = temperaturas[i][j];
                
                
            }
            
            System.out.println("La media de la localidad es: " + (suma / 4));
            System.out.println(" ");
            suma = 0;
        }
        System.out.println("La temperatura maxima es: " + maxima + 
                " en la loclidad " + (localidad + 1) + " en el dia " + (dia + 1));
        
    }
}
