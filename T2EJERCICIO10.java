/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.t2ejercicio10;

/**
 *
 * @author JOEL
 */
import java.util.Scanner;
public class T2EJERCICIO10 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[][] matriz = new int[3][5];

        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {

                System.out.print("Ingrese un numero: ");
                int numero = sc.nextInt();

                matriz[i][j] = numero + ((i + 1) * (j + 1));
            }
        }

        System.out.println("Matriz modificada:");

        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                System.out.print(matriz[i][j] + "\t");
            }
            System.out.println();
        }

        sc.close();
    }
}