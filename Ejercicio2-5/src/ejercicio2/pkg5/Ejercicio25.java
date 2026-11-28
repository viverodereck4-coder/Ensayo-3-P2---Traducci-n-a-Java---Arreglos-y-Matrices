/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicio2.pkg5;

import java.util.Scanner;

/**
 *
 * @author Dereck Vivero
 */
public class Ejercicio25 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] numeros = new int[12];
        int num;

        for (int i = 0; i < 12; i++) {
            do {
                System.out.print("Ingrese un número positivo para la posición " + i + ": ");
                num = sc.nextInt();
            } while (num <= 0);

            numeros[i] = num + i;
        }

        for (int i = 0; i < 12; i++) {
            System.out.println("Posición " + i + ": " + numeros[i]);
        }
    }
}
