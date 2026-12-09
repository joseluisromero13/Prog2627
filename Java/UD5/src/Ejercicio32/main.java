/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ejercicio32;
import java.util.Scanner;
/**
 *
 * @author José Luis
 */
public class main {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.print("Introduce el primer número: ");
        int num1 = entrada.nextInt();

        System.out.print("Introduce el segundo número: ");
        int num2 = entrada.nextInt();

        System.out.println("¿" + num1 + " es par? " + UtilidadesMatematicas.esPar(num1));
        System.out.println("¿" + num2 + " es par? " + UtilidadesMatematicas.esPar(num2));

        System.out.println("¿" + num1 + " es positivo? " + UtilidadesMatematicas.esPositivo(num1));
        System.out.println("¿" + num2 + " es positivo? " + UtilidadesMatematicas.esPositivo(num2));

        System.out.println("¿" + num1 + " es múltiplo de " + num2 + "? " + UtilidadesMatematicas.esMultiplo(num1, num2));
        System.out.println("¿" + num2 + " es múltiplo de " + num1 + "? " + UtilidadesMatematicas.esMultiplo(num2, num1));

        System.out.println("El mayor entre " + num1 + " y " + num2 + " es: " + UtilidadesMatematicas.mayor(num1, num2));

        entrada.close();
    }
}
