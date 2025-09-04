/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.ejercicio_resuelto_14;

import java.util.Scanner;

/**
 *
 * @author Usuario
 */
public class Ejercicio_resuelto_14 {

    public static void main(String[] args) {
        double numero, cuadrado, cubo;

        Scanner scanner = new Scanner(System.in); // lectura de la entrada del teclado

        System.out.println("Ingresa un número:");
        numero = scanner.nextDouble();

        cuadrado = Calculos.calcular_cuadrado(numero);
        cubo = Calculos.calcular_cubo(numero);

        System.out.println("Número: " + numero);
        System.out.println("Cuadrado: " + cuadrado);
        System.out.println("Cubo: " + cubo);

        scanner.close();
    }
}
