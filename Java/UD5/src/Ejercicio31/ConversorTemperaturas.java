/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ejercicio31;

/**
 *
 * @author 04_1DAW
 */
public class ConversorTemperaturas {
    
    public static double celsiusAFahrenheit(double celsius){
        double f;
        f = (celsius * (9/5)) +32;
        return f;
    }
    
    public static double fahrenheitACelsius(double fahrenheit){
        double c;
        c = (fahrenheit -32) * (5/9);
        return c;
    }
    
    
    public static double celsiusAKelvin(double celsius){
        double k;
        k = celsius + 273.15;
        return k;
    }
    
}
