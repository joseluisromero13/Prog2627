/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ejercicio17;

import java.util.Random;
import java.util.Scanner;

/**
 *
 * @author 04_1DAW
 */
public class Ejer17 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        String nombre = entrada.nextLine();
        int maximo = entrada.nextInt();
        Random generador = new Random();
        int numero =  generador.nextInt(maximo + 1);
        
        
        System.out.println(nombre);
        System.out.println(numero);        
        
        
        
    }
}
