/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package principal;
import modelo.Alumno;
import utilidades.CalculadoraNotas;
/**
 *
 * @author 04_1DAW
 */
public class Principal {
    public static void main(String[] args) {
        Alumno a1 = new Alumno("Juan", 5.5);
        Alumno a2 = new Alumno("Maria", 4.4);
        Alumno a3 = new Alumno("Juana", 9.4);
    
        System.out.println("Está Aprobado?:" + CalculadoraNotas.esAprobado(a1.getNota()));
        System.out.println("Está Aprobado?:" + CalculadoraNotas.esAprobado(a2.getNota()));
        System.out.println("Está Aprobado?:" + CalculadoraNotas.esAprobado(a3.getNota()));
        
        System.out.println("Media nota 1 y nota 2: " + CalculadoraNotas.calcularMedia(a1.getNota(), a3.getNota()));
        
        
    }
    
}
