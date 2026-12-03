/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ud5.Ejemplos;

/**
 *
 * @author 04_1DAW
 */
public class MainBanco {
    public static void main(String[] args) {
        
        Cuenta_Bancaria c1 = new Cuenta_Bancaria("pepe", 300);
        
        Cuenta_Bancaria c2 = new Cuenta_Bancaria();
        
        c2.titular = "Juan";
        c2.saldo = 10;
        
        c1.mostradorSaldo();
        c2.mostradorSaldo();
        
        
    }
}
