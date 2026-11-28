/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.t2ejercicio3;

/**
 *
 * @author JOEL
 */
import java.util.Scanner;
public class T2EJERCICIO3 {



    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] numeros = new int[15];

        int mayor;
        int menor;
        int posicionMayor = 0;
        int posicionMenor = 0;

        for (int i = 0; i < numeros.length; i++) {
            System.out.print("Ingrese un numero entero: ");
            numeros[i] = sc.nextInt();
        }

        mayor = numeros[0];
        menor = numeros[0];

        for (int i = 1; i < numeros.length; i++) {

            if (numeros[i] > mayor) {
                mayor = numeros[i];
                posicionMayor = i;
            }

            if (numeros[i] < menor) {
                menor = numeros[i];
                posicionMenor = i;
            }
        }

        System.out.println("Numero mayor: " + mayor);
        System.out.println("Posicion del mayor: " + posicionMayor);

        System.out.println("Numero menor: " + menor);
        System.out.println("Posicion del menor: " + posicionMenor);

        sc.close();
    }
}
