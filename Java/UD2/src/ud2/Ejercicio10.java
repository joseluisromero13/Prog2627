
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ud2;

import java.util.Scanner;

/**
 *
 * @author 04_1DAW
 */
public class Ejercicio10 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        System.out.println("Introduce la primera longitud");
        int a = entrada.nextInt();
        System.out.println("Introduce la segunda longitud");
        int b = entrada.nextInt();
        System.out.println("Introduce la tercera longitud");
        int c = entrada.nextInt();
        boolean estriangulo = (a + b > c) && (a + c > b) && (b + c > a);
        
        if (estriangulo) {
            if (a == b && b == c) {
            System.out.println("Es equilatero");
            } else if (a == b || b == c || a == c) {
                 System.out.println("Es isosceles");
            } else
                 System.out.println("Es escaleno");
        }
        
    }
}


