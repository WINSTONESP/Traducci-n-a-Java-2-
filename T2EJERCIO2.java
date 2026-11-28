/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.t2ejercio2;

/**
 *
 * @author JOEL
 */
import java.util.Scanner;
public class T2EJERCIO2 {
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double[] numeros = new double[10];
        double suma = 0;
        double promedio;

        for (int i = 0; i < numeros.length; i++) {
            System.out.print("Ingrese un numero real: ");
            numeros[i] = sc.nextDouble();

            suma = suma + numeros[i];
        }

        promedio = suma / numeros.length;

        System.out.println("Suma total: " + suma);
        System.out.println("Promedio: " + promedio);

        sc.close();
    }
}