/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ud5.Ejemplos;

/**
 *
 * @author 04_1DAW
 */
public class Cuenta_Bancaria {
    String titular;
    double saldo;
    
    
    void ingresar(double cantidad){
        saldo +=cantidad;
    }
    
    void mostradorSaldo(){
        System.out.println(titular + ": " + saldo + " euros");
    }
    
    
    public Cuenta_Bancaria(){
        
    }
    
    public Cuenta_Bancaria(String titular, double saldo){
        
        
        this.titular = titular;
        this.saldo = saldo;
    }
    
        public Cuenta_Bancaria(double saldo){
        
            if (saldo >= 0){
                this.saldo = saldo;
            } else {
                this.saldo = 0;
            }
                
    }
}
