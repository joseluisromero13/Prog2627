/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package utilidades;
import modelo.Alumno;
/**
 *
 * @author 04_1DAW
 */
public class CalculadoraNotas {
    public static double esAprobado(double nota){
        if (nota >= 5){
            return nota;
        } else 
            return 0.0;
    }
    
    public static double calcularMedia(double nota1, double nota2){
        double media = (nota1 + nota2) / 2;
        return media;
    }
    
}
