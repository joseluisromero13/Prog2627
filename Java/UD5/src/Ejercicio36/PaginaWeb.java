/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ejercicio36;

/**
 *
 * @author 04_1DAW
 */
public class PaginaWeb {
    //Atributos
    String titulo;
    static int visitas;

    public PaginaWeb(String titulo) {
        this.titulo = titulo;
    }
    
    public static void visitar(){
        visitas++;  
    }
    
    public static int getContador(){
        return visitas;
    }
    
    
    
}
