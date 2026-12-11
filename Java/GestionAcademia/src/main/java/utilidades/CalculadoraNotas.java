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
    public static boolean esAprobado(double nota){
        boolean aprobado;
        if (nota >= 5){
            return aprobado = true;
        } else 
            return aprobado = false;
    }
    
    public static double calcularMedia(double nota1, double nota2){
        double media = (nota1 + nota2) / 2;
        return media;
    }
    
}
