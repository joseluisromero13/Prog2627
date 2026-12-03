/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ejer21;

/**
 *
 * @author 04_1DAW
 */
public class Libro {
    String titulo;
    String autor;
    int numeroPaginas;
    
    
    void mostrar(){
        System.out.println("Titulo: " + titulo);
        System.out.println("Autor: " + autor);
        System.out.println("Numero Páginas: " + numeroPaginas);
    }
    
    
    public Libro(String titulo, String autor){
        this.autor = autor;
        this.titulo = titulo;
        this.numeroPaginas = 100;
    }
    
    
    public Libro(String titulo, String autor, int numeroPaginas){
        this.titulo = titulo;
        this.autor = autor;
        this.numeroPaginas = 100;
    }
    
}
