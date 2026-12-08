/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ejercicio27;

/**
 *
 * @author José Luis
 */
public class CuentaBancaria {
    // Atributos privados
    String titular;
    double saldo;

    public CuentaBancaria(String titular, double saldo) {
        this.titular = titular;
        this.saldo = saldo;
    }

    public String getTitular() {
        return titular;
    }

    public double getSaldo() {
        return saldo;
    }

    public void ingresar(double cantidad) {
        if (cantidad > 0) {
            this.saldo += cantidad;
        } else {
            System.out.println("Error: la cantidad a ingresar debe ser mayor que 0.");
        }
    }

    public void retirar(double cantidad) {
        if (cantidad <= 0) {
            System.out.println("Error: la cantidad a retirar debe ser mayor que 0.");
        } else if (cantidad > this.saldo) {
            System.out.println("Error: saldo insuficiente para retirar " + cantidad + " €.");
        } else {
            this.saldo -= cantidad;
        }
    }

    public void mostrarInformacion() {
        System.out.println("Titular: " + this.titular + " | Saldo actual: " + this.saldo + " €");
    }
}
