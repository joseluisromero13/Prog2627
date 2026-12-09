/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ejercicio31;
import java.util.Scanner;
/**
 *
 * @author 04_1DAW
 */
public class Main {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
    
        System.out.print("Introduce grados Celsius para convertir a Fahrenheit: ");
        double fahrenhait = ConversorTemperaturas.celsiusAFahrenheit(entrada.nextDouble());

        System.out.print("Introduce grados Fahrenheit para convertir a Celsius: ");
        double celsius = ConversorTemperaturas.fahrenheitACelsius(entrada.nextDouble());

        System.out.print("Introduce grados Celsius para convertir a Kelvin: ");
        double kelvin = ConversorTemperaturas.celsiusAKelvin(entrada.nextDouble());
    
        System.out.println(fahrenhait);
        System.out.println(celsius);
        System.out.println(kelvin);
    }
    
            
           
}
