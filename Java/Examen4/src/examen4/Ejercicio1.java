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
public class Ejercicio1 {

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        String[] nombres = new String[2];
        int[] edades = new int[2];

        String recoger = "";

        for (int i = 0; i < 2; i++) {
            System.out.println("Escribe el nombre");
            nombres[i] = entrada.nextLine();
        }

        for (int i = 0; i < 2; i++) {
            System.out.println("Escribe la edad");
            edades[i] = entrada.nextInt();

        }
        for (int i = 0; i < edades.length; i++) {
            System.out.println("El nombre es: " + nombres[i] + " y la edad: " + edades[i]);
        }
        for (int i = 0; i < edades.length; i++) {
            if (edades[i] >= 18) {
                System.out.println(nombres[i] + " es mayor de edad, tiene " + edades[i]);
            }
        }
    }
}
