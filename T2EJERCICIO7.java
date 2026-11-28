/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.t2ejercicio7;

/**
 *
 * @author JOEL
 */
import java.util.Scanner;
public class T2EJERCICIO7 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[][] matriz = new int[4][4];
        int suma = 0;

        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                System.out.print("Ingrese un numero: ");
                matriz[i][j] = sc.nextInt();

                suma = suma + matriz[i][j];
            }
        }

        System.out.println("Suma total: " + suma);

        sc.close();
    }
}
