/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicio2.pkg10;

import java.util.Scanner;

/**
 *
 * @author Dereck Vivero
 */
public class Ejercicio210 {

    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);
        int[][] matriz = new int[3][5];
        int num;

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 5; j++) {
                System.out.print("Ingrese el valor [" + i + "][" + j + "]: ");
                num = sc.nextInt();
                matriz[i][j] = num + (i * j);
            }
        }

        System.out.println("Matriz resultante:");

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 5; j++) {
                System.out.print(matriz[i][j] + "\t");
            }
            System.out.println();
        }
    }
}
