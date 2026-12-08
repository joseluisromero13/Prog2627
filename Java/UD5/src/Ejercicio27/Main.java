/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ejercicio27;

/**
 *
 * @author José Luis
 */
public class Main {
    public static void main(String[] args) {
        CuentaBancaria cuenta = new CuentaBancaria("José Luis", 250.0);
        cuenta.mostrarInformacion();

        // Ingreso válido
        cuenta.ingresar(100.0);
        cuenta.mostrarInformacion();

        // Intento de ingreso inválido (cero o negativo)
        cuenta.ingresar(0);
        cuenta.ingresar(-25.0);

        
        
        // Retirada válida
        cuenta.retirar(75.0);
        cuenta.mostrarInformacion();
        
        

        // Intentos de retirada inválidos
        cuenta.retirar(-10.0);
        // Supera el saldo disponible
        cuenta.retirar(500.0);

        // Estado final de la cuenta
        cuenta.mostrarInformacion();
    }
}
