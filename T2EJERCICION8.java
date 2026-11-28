/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.t2ejercicion8;

/**
 *
 * @author JOEL
 */
import java.util.Scanner;
public class T2EJERCICION8 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[][] matriz = new int[4][4];
        int suma = 0;

        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                System.out.print("Ingrese un numero: ");
                matriz[i][j] = sc.nextInt();
            }
        }

        System.out.println("Diagonal principal:");

        for (int i = 0; i < matriz.length; i++) {
            System.out.println(matriz[i][i]);

            suma = suma + matriz[i][i];
        }

        System.out.println("Suma de la diagonal: " + suma);

        sc.close();
    }
}